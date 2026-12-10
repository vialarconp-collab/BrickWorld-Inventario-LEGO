package cl.duoc.brickworld.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class MainController {

    @FXML
    private void abrirProductos(ActionEvent event) {
        System.out.println("Abrir Productos");
    }

    @FXML
    private void abrirProveedores(ActionEvent event) {
        System.out.println("Abrir Proveedores");
    }

    @FXML
    private void salir(ActionEvent event) {
        Platform.exit();
    }
}