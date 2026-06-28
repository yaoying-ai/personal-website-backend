package com.personalweb.service;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class KnowledgeService {

    private static final Logger log = LoggerFactory.getLogger(KnowledgeService.class);

    private final EmbeddingStore<TextSegment> embeddingStore;
    private final EmbeddingModel embeddingModel;

    public KnowledgeService(@Qualifier("embeddingStore") EmbeddingStore<TextSegment> embeddingStore,
                            EmbeddingModel embeddingModel) {
        this.embeddingStore = embeddingStore;
        this.embeddingModel = embeddingModel;
    }

    @PostConstruct
    public void initKnowledgeBase() {
        try {
            List<Document> documents = loadDocuments();
            if (documents.isEmpty()) {
                log.info("No documents found for knowledge base");
                return;
            }
            DocumentSplitter splitter = DocumentSplitters.recursive(500, 50);
            List<TextSegment> segments = documents.stream()
                    .flatMap(doc -> splitter.split(doc).stream())
                    .collect(Collectors.toList());
            var response = embeddingModel.embedAll(segments);
            embeddingStore.addAll(response.content(), segments);
            log.info("Ingested {} segments into knowledge base", segments.size());
        } catch (Exception e) {
            log.warn("Failed to initialize knowledge base: {}", e.getMessage());
        }
    }

    private List<Document> loadDocuments() throws Exception {
        Path staticDir = Paths.get(
                getClass().getClassLoader().getResource("static").toURI()
        );
        List<Document> docs = new java.util.ArrayList<>();
        try (Stream<Path> files = Files.walk(staticDir)) {
            files.filter(Files::isRegularFile)
                 .filter(p -> p.toString().endsWith(".html"))
                 .forEach(p -> {
                     try {
                         String content = Files.readString(p);
                         String relative = staticDir.relativize(p).toString();
                         docs.add(Document.from(
                                 content,
                                 dev.langchain4j.data.document.Metadata.from(
                                         "source", relative
                                 )
                         ));
                     } catch (Exception e) {
                         log.warn("Failed to read {}: {}", p, e.getMessage());
                     }
                 });
        }
        return docs;
    }
}
