package cl.duoc.brickworld.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private void abrirProductos(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/cl/duoc/brickworld/view/productos-view.fxml"));

            Stage ventana = new Stage();
            ventana.setTitle("Gestión de productos");
            ventana.setScene(new Scene(loader.load()));
            ventana.show();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void abrirProveedores(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/cl/duoc/brickworld/view/proveedores-view.fxml"));

            Stage ventana = new Stage();
            ventana.setTitle("Gestión de proveedores");
            ventana.setScene(new Scene(loader.load()));
            ventana.show();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void salir(ActionEvent event) {
        Platform.exit();
    }
}