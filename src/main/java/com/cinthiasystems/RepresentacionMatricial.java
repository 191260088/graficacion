package com.cinthiasystems.graficacion;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Affine;
import javafx.stage.Stage;



public class RepresentacionMatricial extends Application {
    @Override
    public void start(Stage stage) {
        int width = 500;
        int height = 400;

        // Rectángulo original (rojo)
        Rectangle rect = new Rectangle(width / 2.0 - 50, height / 2.0 - 30, 100, 60);
        rect.setFill(Color.RED);

        // Copia (azul)
        Rectangle rectTransformado = new Rectangle(width / 2.0 - 50, height / 2.0 - 30, 100, 60);
        rectTransformado.setFill(Color.BLUE);

        // Centro del rectángulo
        double cx = rectTransformado.getX() + rectTransformado.getWidth() / 2.0;
        double cy = rectTransformado.getY() + rectTransformado.getHeight() / 2.0;

        // Ángulo de rotación
        double angle = Math.toRadians(45);
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);

        // Matriz con rotación respecto al centro y traslación en X
        double tx = cx - cos * cx + sin * cy + 120;
        double ty = cy - sin * cx - cos * cy;

        Affine rotationMatrix = new Affine(
                cos, -sin, tx,
                sin,  cos, ty
        );

        rectTransformado.getTransforms().add(rotationMatrix);

        Group root = new Group(rect, rectTransformado);
        Scene scene = new Scene(root, width, height);

        stage.setTitle("Representación Matricial de Transformaciones");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}