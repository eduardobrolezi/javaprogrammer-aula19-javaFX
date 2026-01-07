package br.com.aula.impacta.javafx.ultimateclassjavafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.LinearGradient;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Pane root = (Pane) FXMLLoader.load(getClass().getResource("javafxteste.fxml"));
        Scene scene = new Scene(root);
        root.setOpacity(0.5);
        scene.setFill(LinearGradient.valueOf("from 0% 0% to 100% 100%, blue 60%, purple 100%, pink 100%"));
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
