package cl.duoc.brickworld.controller;

import cl.duoc.brickworld.dao.*;
import cl.duoc.brickworld.modelo.Minifigura;
import cl.duoc.brickworld.modelo.Producto;
import cl.duoc.brickworld.modelo.Proveedor;
import cl.duoc.brickworld.modelo.SetLego;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class ProductoController {

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPrecioBase;

    @FXML
    private TextField txtStock;

    @FXML
    private TextField txtCantidadPiezas;

    @FXML
    private TextField txtEdadRecomendada;

    @FXML
    private TextField txtPersonaje;

    @FXML
    private ComboBox<String> cbTipo;

    @FXML
    private ComboBox<String> cbEstado;

    @FXML
    private ComboBox<Proveedor> cbProveedor;

    @FXML
    private ComboBox<String> cbRareza;

    @FXML
    private Button btnAgregar;

    @FXML
    private Button btnModificar;

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnLimpiar;

    @FXML
    private Button btnVolver;

    @FXML
    private TableView<Producto> tblProductos;

    @FXML
    private TableColumn<Producto, String> colCodigo;

    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, String> colTipo;

    @FXML
    private TableColumn<Producto, Integer> colPrecioBase;

    @FXML
    private TableColumn<Producto, Integer> colStock;

    @FXML
    private TableColumn<Producto, String> colEstado;

    @FXML
    private TableColumn<Producto, String> colProveedor;

    private final ProductoDAO dao = new ProductoDAOimpl();

    private final ProveedorDAO proveedorDAO = new ProveedorDAOimpl();

    public void initialize() {

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecioBase.setCellValueFactory(new PropertyValueFactory<>("precioBase"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colTipo.setCellValueFactory(cellData -> {
            if (cellData.getValue() instanceof SetLego) {
                return new SimpleStringProperty("SET");
            } else {
                return new SimpleStringProperty("MINIFIGURA");
            }
        });
        colProveedor.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getProveedor().getNombreEmpresa()
                )
        );
        cbTipo.getItems().addAll(
                "SET",
                "MINIFIGURA"
        );
        cbEstado.getItems().addAll(
                "Activo",
                "Suspendido",
                "Descontinuado"
        );
        cbRareza.getItems().addAll(
                "Normal",
                "Rara",
                "Exclusiva"
        );
        cargarProveedores();
        listarProductos();
        btnAgregar.setOnAction(e -> guardarProducto());
        btnModificar.setOnAction(e -> modificarProducto());
        btnEliminar.setOnAction(e -> eliminarProducto());
        btnLimpiar.setOnAction(e -> limpiarVentana());
        btnVolver.setOnAction(e -> volver());
        tblProductos.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, anterior, actual) -> seleccionarProducto());

    }

    public void cargarProveedores() {
        try {
            cbProveedor.setItems(
                    FXCollections.observableArrayList(
                            proveedorDAO.listar()));
        } catch (Exception e) {
            mostrarAlerta("Error al cargar proveedores.");
        }
    }

    public void listarProductos() {
        try {

            tblProductos.setItems(
                    FXCollections.observableArrayList(
                            dao.listar()
                    ));
        } catch (Exception e) {
            mostrarAlerta("Error: " + e.getMessage());
        }
    }

    public void guardarProducto() {

        try { String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();

            int precioBase = Integer.parseInt(txtPrecioBase.getText());
            int stock = Integer.parseInt(txtStock.getText());
            String estado = cbEstado.getValue().toString();
            String tipo = cbTipo.getValue().toString();
            Proveedor proveedor = cbProveedor.getValue();

            if (codigo.isEmpty() || nombre.isEmpty() || proveedor == null) {
                mostrarAlerta("Complete todos los campos.");
                return;
            }

            if ("SET".equals(tipo)) {

                int cantidadPiezas =
                        Integer.parseInt(txtCantidadPiezas.getText());
                int edad =
                        Integer.parseInt(txtEdadRecomendada.getText());

                SetLego set = new SetLego(
                        codigo,
                        nombre,
                        precioBase,
                        stock,
                        estado,
                        proveedor,
                        cantidadPiezas,
                        edad
                );

                dao.insertar(set);
            } else {

                String personaje = txtPersonaje.getText().trim();
                String rareza = cbRareza.getValue().toString();
                Minifigura mini = new Minifigura(
                        codigo,
                        nombre,
                        precioBase,
                        stock,
                        estado,
                        proveedor,
                        personaje,
                        rareza
                );
                dao.insertar(mini);
            }

            mostrarAlerta("Producto registrado correctamente.");
            listarProductos();
            limpiarVentana();
        } catch (Exception e) {
            mostrarAlerta("Error: " + e.getMessage());
        }
    }

    //DEJAR EL MOSTRAR ALERTA AL ULTIMO (DA LO MISMO EN REALIDAD, CREO)





    public void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Gestión de Productos");
        alerta.setContentText(mensaje);
        alerta.showAndWait();

    }

}
