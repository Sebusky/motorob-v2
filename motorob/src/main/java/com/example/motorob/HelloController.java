package com.example.motorob;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {

    private void changeScene(ActionEvent event, String fisier) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fisier));
        Scene scene = new Scene(loader.load(), 1100, 700);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void openConverter(ActionEvent event) throws IOException {
        changeScene(event, "motor-view.fxml");
    }

    @FXML
    private void openCatalogMotoare(ActionEvent event) throws IOException {
        changeScene(event, "catalog-view.fxml");
    }

    @FXML
    private void openPidfController(ActionEvent event) throws IOException {
        changeScene(event, "pidf-view.fxml");
    }
}
