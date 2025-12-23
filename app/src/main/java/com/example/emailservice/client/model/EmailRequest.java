package com.example.emailservice.client.model;

public class EmailRequest {
    private String toAddress;
    private String content;

    public EmailRequest(String toAddress, String content) {
        this.toAddress = toAddress;
        this.content = content;
    }

    // Getters and Setters
    public String getToAddress() { return toAddress; }
    public void setToAddress(String toAddress) { this.toAddress = toAddress; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}