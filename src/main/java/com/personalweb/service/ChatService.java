package com.personalweb.service;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatLanguageModel chatModel;
    private final ContentRetriever contentRetriever;

    public ChatService(ChatLanguageModel chatModel,
                       ContentRetriever contentRetriever) {
        this.chatModel = chatModel;
        this.contentRetriever = contentRetriever;
    }

    public String chat(String userMessage, boolean useRag) {
        if (useRag) {
            return chatWithRag(userMessage);
        }
        return chatModel.generate(userMessage);
    }

    private String chatWithRag(String userMessage) {
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatLanguageModel(chatModel)
                .contentRetriever(contentRetriever)
                .build();
        return assistant.answer(userMessage);
    }

    interface Assistant {
        String answer(String userMessage);
    }
}
