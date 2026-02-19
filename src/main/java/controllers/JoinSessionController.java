package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import services.ChatSessionService;

public class JoinSessionController {

    @FXML private TextField nameField;
    @FXML private TextField sessionIdField;

    private final ChatSessionService service = new ChatSessionService();

    @FXML
    public void handleJoin() {
        String name = nameField.getText().trim();
        String idText = sessionIdField.getText().trim();

        if (name.isEmpty() || idText.isEmpty()) {
            System.out.println("Enter name and session ID");
            return;
        }

        Long id = Long.parseLong(idText);

        if (service.findById(id) == null) {
            System.out.println("Session not found!");
            return;
        }

        openMessagesWindow(id, name);
    }

    private void openMessagesWindow(Long sessionId, String name) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/message.fxml"));
            Scene scene = new Scene(loader.load());

            MessageController controller = loader.getController();
            controller.setSessionId(sessionId);


            Stage stage = new Stage();
            stage.setTitle("Chat - " + name);
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
