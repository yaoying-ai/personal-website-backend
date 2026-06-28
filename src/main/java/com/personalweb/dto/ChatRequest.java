package com.personalweb.dto;

import jakarta.validation.constraints.NotBlank;

public class ChatRequest {

    @NotBlank
    private String message;

    private boolean useRag;

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public boolean isUseRag() { return useRag; }
    public void setUseRag(boolean useRag) { this.useRag = useRag; }
}
