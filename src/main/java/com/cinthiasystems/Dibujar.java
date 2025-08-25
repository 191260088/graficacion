package com.cinthiasystems.graficacion;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;

public class Dibujar extends Application {
    private Shape figuraActual; // figura seleccionada
    private double startX, startY;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        // ---- Panel lateral ----
        Label lblFigura = new Label("Figura:");
        ComboBox<String> cbFigura = new ComboBox<>();
        cbFigura.getItems().addAll("Línea", "Rectángulo", "Círculo");
        cbFigura.setValue("Línea");

        Label lblColor = new Label("Color:");
        ColorPicker colorPicker = new ColorPicker(Color.BLACK);

        Label lblGrosor = new Label("Grosor:");
        Slider sliderGrosor = new Slider(1, 20, 2);

        Button btnBorrar = new Button("Borrar Figura");

        VBox herramientas = new VBox(15, lblFigura, cbFigura, lblColor, colorPicker, lblGrosor, sliderGrosor, btnBorrar);
        herramientas.setPadding(new Insets(15));
        herramientas.setAlignment(Pos.TOP_CENTER);
        herramientas.setStyle("-fx-background-color: #f4f4f4; -fx-border-color: #cccccc;");
        herramientas.setPrefWidth(200);

        root.setRight(herramientas);

        Scene scene = new Scene(root, 900, 600);

        // ---- Eventos de dibujo ----
        scene.setOnMousePressed((MouseEvent e) -> {
            if (e.getX() < scene.getWidth() - herramientas.getPrefWidth()) {
                startX = e.getX();
                startY = e.getY();

                switch (cbFigura.getValue()) {
                    case "Línea":
                        figuraActual = new Line(startX, startY, startX, startY);
                        break;
                    case "Rectángulo":
                        figuraActual = new Rectangle(startX, startY, 0, 0);
                        break;
                    case "Círculo":
                        figuraActual = new Circle(startX, startY, 0);
                        break;
                }

                figuraActual.setStroke(Color.BLACK);
                figuraActual.setStrokeWidth(2);
                figuraActual.setFill(Color.TRANSPARENT);

                root.getChildren().add(figuraActual);

                // Seleccionar figura con clic
                figuraActual.setOnMouseClicked(ev -> {
                    figuraActual = (Shape) ev.getSource();
                    colorPicker.setValue((Color) figuraActual.getStroke());
                    sliderGrosor.setValue(figuraActual.getStrokeWidth());
                    ev.consume();
                });
            }
        });

        scene.setOnMouseDragged((MouseEvent e) -> {
            if (figuraActual != null) {
                if (figuraActual instanceof Line line) {
                    line.setEndX(e.getX());
                    line.setEndY(e.getY());
                } else if (figuraActual instanceof Rectangle rect) {
                    rect.setX(Math.min(startX, e.getX()));
                    rect.setY(Math.min(startY, e.getY()));
                    rect.setWidth(Math.abs(e.getX() - startX));
                    rect.setHeight(Math.abs(e.getY() - startY));
                } else if (figuraActual instanceof Circle circ) {
                    double radio = Math.hypot(e.getX() - startX, e.getY() - startY);
                    circ.setRadius(radio);
                }
            }
        });

        // ---- Panel de propiedades ----
        colorPicker.setOnAction(e -> {
            if (figuraActual != null) {
                figuraActual.setStroke(colorPicker.getValue());
            }
        });

        sliderGrosor.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (figuraActual != null) {
                figuraActual.setStrokeWidth(newVal.doubleValue());
            }
        });

        btnBorrar.setOnAction(e -> {
            if (figuraActual != null) {
                root.getChildren().remove(figuraActual);
                figuraActual = null;
            }
        });

        stage.setTitle("dibujar figuras");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}