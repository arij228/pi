package controllers;

import entities.ChatSession;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import services.ChatSessionService;

import java.util.ArrayList;

public class CreateSessionController {

    private final ChatSessionService service = new ChatSessionService();

    @FXML
    public void handleCreateSession() {

        ChatSession cs = new ChatSession(null, new ArrayList<>(), new ArrayList<>());
        service.create(cs);

        System.out.println("Session created ID = " + cs.getId());

        openJoinScreen();
    }

    private void openJoinScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/chatsession.fxml"));
            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setTitle("Enter Session ID");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
