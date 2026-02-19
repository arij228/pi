package controllers;

import entities.Message;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import services.MessageService;

public class MessageController {

    @FXML private TextField senderField;
    @FXML private TextField receiverField;
    @FXML private TextField contentField;
    @FXML private TextField typeField;
    @FXML private TextField idField;
    @FXML private Label sessionLabel;
    @FXML private ListView<Message> messageList;

    private final MessageService service = new MessageService();
    private Long currentSessionId;

    // ================= INITIALIZE =================
    @FXML
    public void initialize() {

        // Disable manual ID editing
        idField.setEditable(false);

        // Custom display format for messages
        messageList.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Message m, boolean empty) {
                super.updateItem(m, empty);

                if (empty || m == null)
                    setText(null);
                else
                    setText(
                            m.getId() + " | " +
                                    m.getSender() + " → " +
                                    m.getReceiver() + " : " +
                                    m.getContent()
                    );
            }
        });

        // Click message → autofill fields
        messageList.setOnMouseClicked(e -> {

            Message m = messageList.getSelectionModel().getSelectedItem();
            if (m == null) return;

            idField.setText(String.valueOf(m.getId()));
            senderField.setText(m.getSender());
            receiverField.setText(m.getReceiver());
            contentField.setText(m.getContent());
            typeField.setText(m.getType());
        });
    }

    // ================= SET SESSION =================
    public void setSessionId(Long sessionId) {
        this.currentSessionId = sessionId;
        sessionLabel.setText("Session #" + sessionId);
        loadMessages();
    }

    // ================= ADD =================
    @FXML
    public void handleAdd() {

        if (currentSessionId == null) {
            System.out.println("No session selected");
            return;
        }

        if (senderField.getText().isEmpty() ||
                contentField.getText().isEmpty()) {
            System.out.println("Sender and content required");
            return;
        }

        Message m = new Message(
                currentSessionId,
                senderField.getText(),
                receiverField.getText(),
                contentField.getText(),
                typeField.getText()
        );

        service.create(m);
        loadMessages();
        clearFields();
    }

    // ================= UPDATE =================
    @FXML
    public void handleUpdate() {

        Message m = messageList.getSelectionModel().getSelectedItem();

        if (m == null) {
            System.out.println("Select message first");
            return;
        }

        m.setSender(senderField.getText());
        m.setReceiver(receiverField.getText());
        m.setContent(contentField.getText());
        m.setType(typeField.getText());

        service.update(m);

        loadMessages();
        clearFields();
    }

    // ================= DELETE =================
    @FXML
    public void handleDelete() {

        Message m = messageList.getSelectionModel().getSelectedItem();

        if (m == null) {
            System.out.println("Select message first");
            return;
        }

        service.delete(m.getId());

        loadMessages();
        clearFields();
    }

    // ================= LOAD =================
    private void loadMessages() {

        messageList.getItems().clear();
        messageList.getItems().addAll(
                service.findBySessionId(currentSessionId)
        );
    }

    // ================= CLEAR =================
    private void clearFields() {
        senderField.clear();
        receiverField.clear();
        contentField.clear();
        typeField.clear();
        idField.clear();
    }
}
