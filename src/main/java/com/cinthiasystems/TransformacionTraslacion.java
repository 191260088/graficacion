package com.cinthiasystems.graficacion;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Translate;
import javafx.stage.Stage;

public class TransformacionTraslacion extends Application {

    @Override
    public void start(Stage stage) {
        // Rectángulo original (rojo)
        Rectangle rect1 = new Rectangle(50, 50, 100, 100);
        rect1.setFill(Color.RED);

        // Rectángulo trasladado (azul)
        Rectangle rect2 = new Rectangle(50, 50, 100, 100);
        rect2.setFill(Color.BLUE);

        // Aplicar traslación a rect2
        Translate translate = new Translate(150, 50); // dx=150, dy=50
        rect2.getTransforms().add(translate);

        // Crear escena
        Group root = new Group(rect1, rect2);
        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Transformación: Traslación ");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}