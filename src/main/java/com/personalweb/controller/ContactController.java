package com.personalweb.controller;

import com.personalweb.dto.ContactRequest;
import com.personalweb.entity.ContactMessage;
import com.personalweb.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    public ResponseEntity<?> submitContact(@Valid @RequestBody ContactRequest request) {
        ContactMessage saved = contactService.saveMessage(request);
        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "感谢您的留言，我会尽快回复！",
                "id", saved.getId()
        ));
    }
}
