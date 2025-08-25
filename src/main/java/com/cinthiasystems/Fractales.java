package com.cinthiasystems.graficacion;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.stage.Stage;



public class Fractales extends Application{
    @Override
    public void start(Stage stage) {
        int width = 800;
        int height = 600;

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Fondo
        gc.setFill(Color.WHITESMOKE);
        gc.fillRect(0, 0, width, height);

        // Dibujar árbol fractal
        gc.setStroke(Color.DARKGREEN);
        gc.setLineWidth(2);

        // Llamada recursiva inicial
        drawFractalTree(gc, width / 2, height - 50, -90, 100, 8);

        Group root = new Group(canvas);
        Scene scene = new Scene(root, width, height);

        stage.setTitle("Fractal");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Dibuja un árbol fractal de forma recursiva
     * @param gc    contexto gráfico
     * @param x1    punto inicial X
     * @param y1    punto inicial Y
     * @param angle ángulo de la rama
     * @param length longitud de la rama
     * @param depth profundidad de recursión
     */
    private void drawFractalTree(GraphicsContext gc, double x1, double y1, double angle, double length, int depth) {
        if (depth == 0) return;

        // Calcular el extremo de la rama
        double x2 = x1 + Math.cos(Math.toRadians(angle)) * length;
        double y2 = y1 + Math.sin(Math.toRadians(angle)) * length;

        // Dibujar la rama
        gc.strokeLine(x1, y1, x2, y2);

        // Recursión: bifurcaciones
        drawFractalTree(gc, x2, y2, angle - 30, length * 0.7, depth - 1); // Rama izquierda
        drawFractalTree(gc, x2, y2, angle + 30, length * 0.7, depth - 1); // Rama derecha
    }

    public static void main(String[] args) {
        launch();
    }
}

