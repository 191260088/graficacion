package com.cinthiasystems.graficacion.Controller;

import javafx.fxml.FXML;
import javafx.scene.shape.Circle;

public class TransformacionEscalamiento {

    @FXML
    private Circle circle;

    @FXML
    private void aplicarEscalamiento() {
        // Escalar el círculo al 1.5x en X y Y
        circle.setScaleX(circle.getScaleX() * 1.5);
        circle.setScaleY(circle.getScaleY() * 1.5);
    }
}
