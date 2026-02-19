package entities;

import java.time.LocalDateTime;

public class Message {
    private Long id;
    private Long sessionId;
    private String sender;
    private String receiver;
    private LocalDateTime timestamp;
    private String content;
    private String type;

    // Used by MessageController.handleAdd() - no sessionId yet
    public Message(String sender, String receiver, String content, String type) {
        this.sender = sender;
        this.receiver = receiver;
        this.timestamp = LocalDateTime.now();
        this.content = content;
        this.type = type;
    }

    // Used when creating a message inside a session
    public Message(Long sessionId, String sender, String receiver, String content, String type) {
        this.sessionId = sessionId;
        this.sender = sender;
        this.receiver = receiver;
        this.timestamp = LocalDateTime.now();
        this.content = content;
        this.type = type;
    }

    // Used when loading from DB
    public Message(Long id, Long sessionId, String sender, String receiver, LocalDateTime timestamp, String content, String type) {
        this.id = id;
        this.sessionId = sessionId;
        this.sender = sender;
        this.receiver = receiver;
        this.timestamp = timestamp;
        this.content = content;
        this.type = type;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSessionId() { return sessionId; }
    public void setSessionId(Long sessionId) { this.sessionId = sessionId; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    @Override
    public String toString() {
        return sender + ": " + content;
    }
}