package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Botones
        Button norte = new Button("Norte");
        Button sur = new Button("Sur");
        Button este = new Button("Este");
        Button oeste = new Button("Oeste");
        Button centro = new Button("Centro");

        // BorderPane
        BorderPane root = new BorderPane();


        root.setTop(norte);
        root.setBottom(sur);
        root.setRight(este);
        root.setLeft(oeste);
        root.setCenter(centro);

        // Escena
        Scene scene = new Scene(root, 400, 300);

        // Ventana
        stage.setTitle("Ejercicio 6");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}