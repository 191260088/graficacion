module com.cinthiasystems.graficacion {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.cinthiasystems.graficacion to javafx.fxml;
    exports com.cinthiasystems.graficacion;
    exports com.cinthiasystems.graficacion.Controller;
    opens com.cinthiasystems.graficacion.Controller to javafx.fxml;
}