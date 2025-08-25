package com.cinthiasystems.graficacion;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.CubicCurve;
import javafx.scene.shape.Line;
import javafx.scene.shape.QuadCurve;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Bezier extends Application {
    @Override
    public void start(Stage stage) {
        // --- Curva Bézier Cuadrática ---
        QuadCurve quadCurve = new QuadCurve();
        quadCurve.setStartX(50);
        quadCurve.setStartY(200);
        quadCurve.setControlX(150);
        quadCurve.setControlY(50);
        quadCurve.setEndX(250);
        quadCurve.setEndY(200);
        quadCurve.setStroke(Color.RED);
        quadCurve.setFill(null);
        quadCurve.setStrokeWidth(2);

        // Puntos de control (visualización)
        Circle qControl = new Circle(150, 50, 4, Color.BLACK);
        Line qHelper1 = new Line(50, 200, 150, 50);
        Line qHelper2 = new Line(250, 200, 150, 50);
        qHelper1.setStroke(Color.GRAY);
        qHelper2.setStroke(Color.GRAY);
        qHelper1.getStrokeDashArray().addAll(5d, 5d);
        qHelper2.getStrokeDashArray().addAll(5d, 5d);

        // --- Curva Bézier Cúbica ---
        CubicCurve cubicCurve = new CubicCurve();
        cubicCurve.setStartX(300);
        cubicCurve.setStartY(200);
        cubicCurve.setControlX1(350);
        cubicCurve.setControlY1(50);
        cubicCurve.setControlX2(450);
        cubicCurve.setControlY2(350);
        cubicCurve.setEndX(550);
        cubicCurve.setEndY(200);
        cubicCurve.setStroke(Color.BLUE);
        cubicCurve.setFill(null);
        cubicCurve.setStrokeWidth(2);

        // Puntos de control (visualización)
        Circle cControl1 = new Circle(350, 50, 4, Color.BLACK);
        Circle cControl2 = new Circle(450, 350, 4, Color.BLACK);
        Line cHelper1 = new Line(300, 200, 350, 50);
        Line cHelper2 = new Line(550, 200, 450, 350);
        cHelper1.setStroke(Color.GRAY);
        cHelper2.setStroke(Color.GRAY);
        cHelper1.getStrokeDashArray().addAll(5d, 5d);
        cHelper2.getStrokeDashArray().addAll(5d, 5d);

        // Agrupar todo
        Group root = new Group(
                quadCurve, qControl, qHelper1, qHelper2,
                cubicCurve, cControl1, cControl2, cHelper1, cHelper2
        );

        Scene scene = new Scene(root, 600, 400, Color.WHITESMOKE);
        stage.setTitle("Curvas Bézier en JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}