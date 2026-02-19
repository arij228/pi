package controllers;

import entities.ChatSession;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import services.ChatSessionService;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class ChatSessionController {

    @FXML private TextField membersField;
    @FXML private TextField idField;

    private final ChatSessionService service = new ChatSessionService();

    // CREATE SESSION
    @FXML
    public void handleCreateSession() {

        List<String> members = Arrays.asList(membersField.getText().split(","));

        ChatSession cs = new ChatSession(null, members, new ArrayList<>());
        service.create(cs);

        System.out.println("Created session id = " + cs.getId());

        openChat(cs.getId());
    }

    // JOIN EXISTING SESSION
    @FXML
    public void handleJoinSession() {

        Long id = Long.parseLong(idField.getText());

        if (service.findById(id) == null) {
            System.out.println("Session not found");
            return;
        }

        openChat(id);
    }

    // OPEN MESSAGE SCREEN
    private void openChat(Long sessionId) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/message.fxml"));
            Scene scene = new Scene(loader.load());

            MessageController controller = loader.getController();
            controller.setSessionId(sessionId);

            Stage stage = new Stage();
            stage.setTitle("Chat Session " + sessionId);
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
