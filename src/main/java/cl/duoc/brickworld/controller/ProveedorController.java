package cl.duoc.brickworld.controller;

import cl.duoc.brickworld.dao.ProveedorDAO;
import cl.duoc.brickworld.dao.ProveedorDAOimpl;
import cl.duoc.brickworld.modelo.Proveedor;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class ProveedorController {
    @FXML
    private TextField txtRut, txtEmpresa, txtTelefono;

    @FXML
    private Button btnAgregar, btnModificar,
            btnEliminar, btnLimpiar, btnVolver;

    @FXML
    private TableView<Proveedor> tblProveedores;

    @FXML
    private TableColumn<Proveedor, String> colRut;

    @FXML
    private TableColumn<Proveedor, String> colEmpresa;

    @FXML
    private TableColumn<Proveedor, String> colTelefono;

    @FXML
    private TableColumn<Proveedor, Integer> colCantidadProductos;

    private final ProveedorDAO dao = new ProveedorDAOimpl();

    public void initialize() {

        colRut.setCellValueFactory(
                new PropertyValueFactory<>("rut"));

        colEmpresa.setCellValueFactory(
                new PropertyValueFactory<>("nombreEmpresa"));

        colTelefono.setCellValueFactory(
                new PropertyValueFactory<>("telefono"));
        colCantidadProductos.setCellValueFactory(
                new PropertyValueFactory<>("productos"));

        listarProveedores();

        btnAgregar.setOnAction(event -> guardarProveedor());
        btnLimpiar.setOnAction(event -> limpiarVentana());
        btnModificar.setOnAction(event -> modificarProveedor());
        btnEliminar.setOnAction(event -> eliminarProveedor());
        btnVolver.setOnAction(event -> volver());
        tblProveedores.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> seleccionarProveedor());
    }
    public void guardarProveedor() {

        try {
            String rut = txtRut.getText().trim();
            String empresa = txtEmpresa.getText().trim();
            String telefono = txtTelefono.getText().trim();

            if (rut.isEmpty() || rut.length() > 12
                    || empresa.length() < 3
                    || empresa.length() > 60
                    || telefono.length() != 9) {

                mostrarAlerta("Revise los datos ingresados");
                return;
            }

            Proveedor proveedor =
                    new Proveedor(rut, empresa, telefono);

            dao.insertar(proveedor);

            mostrarAlerta("Proveedor guardado exitosamente");

            listarProveedores();
            limpiarVentana();

        } catch (Exception e) {
            mostrarAlerta("Error: " + e.getMessage());
        }
    }
    public void modificarProveedor() {

        try {
            String rut = txtRut.getText().trim();
            String empresa = txtEmpresa.getText().trim();
            String telefono = txtTelefono.getText().trim();

            if (rut.isEmpty() || rut.length() > 12
                    || empresa.length() < 3
                    || empresa.length() > 60
                    || telefono.length() != 9
                    //PARA VALIDAR QUE NO HAYAN CARECTERS DIFERENTES DE NUMEROS
                    || telefono.matches("\\d{9}")){

                mostrarAlerta("Revise los datos ingresados");
                return;
            }

            Proveedor proveedorModificado =
                    new Proveedor(rut, empresa, telefono);

            boolean modificado =
                    dao.modificar(proveedorModificado);

            if (modificado) {
                mostrarAlerta("Proveedor modificado exitosamente");
                limpiarVentana();
                listarProveedores();
            } else {
                mostrarAlerta("No se encontró al proveedor");
            }

        } catch (Exception e) {
            mostrarAlerta("Error: " + e.getMessage());
        }
    }
    public void eliminarProveedor() {
        try {
            String rut = txtRut.getText().trim();

            if (rut.isEmpty()) {
                mostrarAlerta("Ingrese el RUT del proveedor");
                return;
            }

            Alert confirmacion = new Alert(
                    Alert.AlertType.CONFIRMATION);

            confirmacion.setTitle("Eliminar proveedor");
            confirmacion.setContentText(
                    "¿Está seguro de eliminar al proveedor?");

            if (confirmacion.showAndWait()
                    .orElse(ButtonType.CANCEL) != ButtonType.OK) {
                return;
            }

            boolean eliminado = dao.eliminar(rut);

            if (eliminado) {
                mostrarAlerta("Proveedor eliminado exitosamente");
                limpiarVentana();
                listarProveedores();
            } else {
                mostrarAlerta("No se encontró al proveedor");
            }

        } catch (Exception e) {
            mostrarAlerta("Error: " + e.getMessage());
        }
    }

    public void listarProveedores() {
        try {
            tblProveedores.setItems(
                    FXCollections.observableArrayList(dao.listar()));
        } catch (Exception e) {
            mostrarAlerta("Error: " + e.getMessage());
        }
    }

    public void limpiarVentana() {
        txtRut.clear();
        txtEmpresa.clear();
        txtTelefono.clear();
        tblProveedores.getSelectionModel().clearSelection();
    }

    public void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Gestión de proveedores");
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    public void volver() {
        Stage stage = (Stage) btnVolver.getScene().getWindow();
        stage.close();
    }
    public void seleccionarProveedor() {
        Proveedor proveedor = tblProveedores.getSelectionModel().getSelectedItem();

        if (proveedor != null) {
            txtRut.setText(proveedor.getRut());
            txtEmpresa.setText(proveedor.getNombreEmpresa());
            txtTelefono.setText(proveedor.getTelefono());
        }
    }
}


