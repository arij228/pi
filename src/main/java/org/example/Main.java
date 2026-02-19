package org.example;



import entities.Message;
import services.ChatSessionService;
import services.MessageService;

public class Main {

    public static void main(String[] args) {

        MessageService ms = new MessageService();
        ChatSessionService csService = new ChatSessionService();

        Message msg = new Message(
                // use a unique ID
                "Alice",
                "Bob",
                "Test add from Main",
                "TEXT"
        );

        ms.create(msg);
        System.out.println("Message added successfully");
        System.out.println("Messages:");
        ms.findAll().forEach(m ->
                System.out.println(m.getSender() + " -> " + m.getContent())
        );

        System.out.println("\nChat Sessions:");
        csService.findAll().forEach(cs ->
                System.out.println(cs.getId() + " " + cs.getMembers())
        );

        Message updatedMessage = new Message(
                // ID MUST exist in DB
                "Alice",
                "mr bean",
                "Edited message content",
                "TEXT"
        );

        ms.update(updatedMessage);
        System.out.println("Message updated successfully");

        boolean deleted = ms.delete(100L);

        if (deleted) {
            System.out.println("Message deleted successfully");
        } else {
            System.out.println("Delete failed");
        }


    }
}