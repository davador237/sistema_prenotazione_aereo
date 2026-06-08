package org.example.sistema_prenotazione;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("hello-view.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 1180, 760);
        scene.getStylesheets().add(
                Objects.requireNonNull(App.class.getResource("style.css")).toExternalForm()
        );

        stage.setTitle("SkyFrance - Sistema di prenotazione voli");
        stage.setMinWidth(1080);
        stage.setMinHeight(720);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
