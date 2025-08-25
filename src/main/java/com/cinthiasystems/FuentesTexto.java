package com.cinthiasystems.graficacion;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class FuentesTexto extends Application {
    @Override
    public void start(Stage stage) {
        // Texto inicial (con mensaje editable)
        Text texto = new Text("Cinthia Martinez");
        texto.setFont(Font.font("Arial", 30));
        texto.setFill(Color.BLACK);
        texto.setX(200);
        texto.setY(200);

        // Campo de texto oculto
        TextField textField = new TextField();
        textField.setVisible(false);

        // ---- Controles ----
        ComboBox<String> comboFuente = new ComboBox<>();
        comboFuente.getItems().addAll("Arial", "Verdana", "Times New Roman", "Comic Sans MS");
        comboFuente.setValue("Arial");

        Slider sliderTamanio = new Slider(10, 100, 30);
        sliderTamanio.setShowTickMarks(true);
        sliderTamanio.setShowTickLabels(true);

        ColorPicker colorPicker = new ColorPicker(Color.BLACK);

        HBox controles = new HBox(15, comboFuente, sliderTamanio, colorPicker);
        controles.setPadding(new Insets(10));

        // ---- Eventos ----
        comboFuente.setOnAction(e -> {
            texto.setFont(Font.font(comboFuente.getValue(), texto.getFont().getSize()));
        });

        sliderTamanio.valueProperty().addListener((obs, oldVal, newVal) -> {
            texto.setFont(Font.font(texto.getFont().getFamily(), newVal.doubleValue()));
        });

        colorPicker.setOnAction(e -> texto.setFill(colorPicker.getValue()));

        // Al hacer clic en el texto → mostrar campo de edición
        texto.setOnMouseClicked(e -> {
            textField.setText(texto.getText());
            textField.setFont(texto.getFont());
            textField.setLayoutX(texto.getX());
            textField.setLayoutY(texto.getY() - 30); // un poco arriba para verse bien
            textField.setVisible(true);
            textField.requestFocus();
        });

        // Al presionar Enter en el campo → actualizar texto
        textField.setOnAction(e -> {
            texto.setText(textField.getText());
            textField.setVisible(false);
        });

        // Layout
        BorderPane root = new BorderPane();
        root.setCenter(texto);
        root.setBottom(controles);
        root.getChildren().add(textField);

        Scene scene = new Scene(root, 700, 400);

        stage.setTitle("Fuente de Texto 2D ");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}