package cl.duoc.brickworld;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


public class BrickWorldApp extends Application {

        @Override
        public void start(Stage stage) throws IOException {

            FXMLLoader fxmlLoader = new FXMLLoader(
                    BrickWorldApp.class.getResource(
                            "/cl/duoc/brickworld/view/main-view.fxml"));

            Scene scene = new Scene(fxmlLoader.load(), 900, 600);

            stage.setTitle("BrickWorld - Sistema de Gestión de Inventario LEGO");
            stage.setScene(scene);
            stage.show();
        }
}
