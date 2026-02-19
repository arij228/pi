package entities;

import java.util.List;

public class ChatSession {

    private Long id;
    private List<String> members;
    private List<Message> messages;

    public ChatSession(Long id,  List<String> members, List<Message> messages) {
        this.id = id;
        this.members = members;
        this.messages = messages;
    }

    public Long getId() { return id; }
    public List<String> getMembers() { return members; }
    public List<Message> getMessages() { return messages; }

    public void setId(Long id) { this.id = id; }
    public void setMembers(List<String> members) { this.members = members; }
    public void setMessages(List<Message> messages) { this.messages = messages; }
}
