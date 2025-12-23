package com.example.emailservice.client.model;

public class EmailBatchRequest {
    private String[] toAddresses;
    private String content;

    public EmailBatchRequest(String[] toAddresses, String content) {
        this.toAddresses = toAddresses;
        this.content = content;
    }

    // Getters and Setters
    public String[] getToAddresses() { return toAddresses; }
    public void setToAddresses(String[] toAddresses) { this.toAddresses = toAddresses; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}