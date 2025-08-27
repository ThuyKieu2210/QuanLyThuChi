package Controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;

public class MainController {

    @FXML
    private AnchorPane rootPane;

    @FXML

    public void initialize() {
        Platform.runLater(() -> {
            rootPane.getScene().getStylesheets().add(getClass().getResource("/application/loginDesign.css").toExternalForm());
        });
    }

}
