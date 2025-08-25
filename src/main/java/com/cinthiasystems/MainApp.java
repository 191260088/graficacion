package com.cinthiasystems.graficacion;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;



public class MainApp extends Application  {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/cinthiasystems/graficacion/transformacion.fxml")
        );
        Scene scene = new Scene(loader.load());
        stage.setTitle("Transformación Escalamiento");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
