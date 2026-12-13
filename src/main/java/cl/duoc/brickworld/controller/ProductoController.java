package cl.duoc.brickworld.controller;

import cl.duoc.brickworld.BrickWorldApp.*;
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
import cl.duoc.brickworld.dao.ProductoDAO;
import cl.duoc.brickworld.dao.ProductoDAOimpl;
import cl.duoc.brickworld.dao.ProveedorDAO;
import cl.duoc.brickworld.dao.ProveedorDAOimpl;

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
        cbTipo.setOnAction(e -> actualizarCampos());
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

        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            //Validaciones de campos
            if (codigo.isEmpty()
                    || nombre.isEmpty()
                    || txtPrecioBase.getText().trim().isEmpty()
                    || txtStock.getText().trim().isEmpty()) {

                mostrarAlerta("Complete todos los campos obligatorios.");
                return;
            }

            if (cbTipo.getValue() == null) {
                mostrarAlerta("Seleccione el tipo de producto.");
                return;
            }

            if (cbEstado.getValue() == null) {
                mostrarAlerta("Seleccione el estado.");
                return;
            }

            if (cbProveedor.getValue() == null) {
                mostrarAlerta("Seleccione un proveedor.");
                return;
            }

            // Validaciones de longitud
            if (codigo.length() < 3 || codigo.length() > 8) {
                mostrarAlerta("El código debe tener entre 3 y 8 caracteres.");
                return;
            }

            if (nombre.length() < 3 || nombre.length() > 50) {
                mostrarAlerta("El nombre debe tener entre 3 y 50 caracteres.");
                return;
            }
            int precioBase;
            int stock;

            try {
                precioBase = Integer.parseInt(txtPrecioBase.getText());
                stock = Integer.parseInt(txtStock.getText());
            } catch (NumberFormatException e) {
                mostrarAlerta("Precio y Stock deben ser números.");
                return;
            }

            if (precioBase <= 0) {
                mostrarAlerta("El precio debe ser mayor a 0.");
                return;
            }
            if (stock < 0) {
                mostrarAlerta("El stock no puede ser negativo.");
                return;
            }
            String estado = cbEstado.getValue();
            String tipo = cbTipo.getValue();
            Proveedor proveedor = cbProveedor.getValue();

            if (dao.buscarPorCodigo(codigo) != null) {
                mostrarAlerta("Ya existe un producto con ese código.");
                return;
            }

            // SET

            if ("SET".equals(tipo)) {

                if (txtCantidadPiezas.getText().trim().isEmpty()
                        || txtEdadRecomendada.getText().trim().isEmpty()) {

                    mostrarAlerta("Complete todos los datos del Set.");
                    return;
                }

                int cantidadPiezas;
                int edad;

                try {
                    cantidadPiezas = Integer.parseInt(txtCantidadPiezas.getText());
                    edad = Integer.parseInt(txtEdadRecomendada.getText());
                } catch (NumberFormatException e) {
                    mostrarAlerta("Cantidad de piezas y edad deben ser numéricos.");
                    return;
                }

                if (cantidadPiezas < 100 || cantidadPiezas > 10000) {
                    mostrarAlerta("La cantidad de piezas debe estar entre 100 y 10000.");
                    return;
                }
                if (edad < 4 || edad > 18) {
                    mostrarAlerta("La edad recomendada debe estar entre 4 y 18 años.");
                    return;
                }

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
            }
            // MINIFIGURA
            else {

                String personaje = txtPersonaje.getText().trim();

                if (personaje.isEmpty()) {
                    mostrarAlerta("El personaje es obligatorio.");
                    return;
                }
                if (personaje.length() < 3 || personaje.length() > 40) {
                    mostrarAlerta("El personaje debe tener entre 3 y 40 caracteres.");
                    return;
                }

                if (cbRareza.getValue() == null) {
                    mostrarAlerta("Seleccione una rareza.");
                    return;
                }

                String rareza = cbRareza.getValue();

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

    public void limpiarVentana(){
        txtCodigo.clear();
        txtNombre.clear();
        txtStock.clear();
        txtPrecioBase.clear();
        txtCantidadPiezas.clear();
        txtEdadRecomendada.clear();
        txtPersonaje.clear();

        cbTipo.setValue(null);
        cbEstado.setValue(null);
        cbProveedor.setValue(null);
        cbRareza.setValue(null);
    }

    public void volver(){
        Stage stage = (Stage) btnVolver.getScene().getWindow();
        stage.close();

    }

    public void modificarProducto() {
        try {
            Producto seleccionado =
                    tblProductos.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                mostrarAlerta("Seleccione un producto.");
                return;
            }

            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();

            int precioBase = Integer.parseInt(txtPrecioBase.getText());
            int stock = Integer.parseInt(txtStock.getText());

            if (cbEstado.getValue() == null || cbTipo.getValue() == null) {
                mostrarAlerta("Complete todos los campos.");
                return;
            }

            String estado = cbEstado.getValue().toString();
            String tipo = cbTipo.getValue().toString();
            Proveedor proveedor = cbProveedor.getValue();

            if (codigo.isEmpty() || nombre.isEmpty() || proveedor == null) {
                mostrarAlerta("Complete todos los campos.");
                return;
            }

            if (!codigo.equals(seleccionado.getCodigo())) {
                mostrarAlerta("No puede modificar el código del producto.");
                return;
            }

            if ((seleccionado instanceof SetLego && !"SET".equals(tipo))
                    || (seleccionado instanceof Minifigura && !"MINIFIGURA".equals(tipo))) {
                mostrarAlerta("No puede cambiar el tipo de producto.");
                return;
            }

            boolean modificado;

            if ("SET".equals(tipo)) {

                int cantidadPiezas =
                        Integer.parseInt(txtCantidadPiezas.getText());

                int edad =
                        Integer.parseInt(txtEdadRecomendada.getText());

                if (cantidadPiezas < 100 || cantidadPiezas > 10000) {
                    mostrarAlerta("La cantidad de piezas debe estar entre 100 y 10000.");
                    return;
                }

                if (edad < 4 || edad > 18) {
                    mostrarAlerta("La edad recomendada debe estar entre 4 y 18 años.");
                    return;
                }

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

                modificado = dao.modificar(set);

            } else {

                String personaje = txtPersonaje.getText().trim();

                if (cbRareza.getValue() == null) {
                    mostrarAlerta("Seleccione la rareza.");
                    return;
                }

                String rareza = cbRareza.getValue().toString();

                if (personaje.isEmpty()) {
                    mostrarAlerta("El personaje es obligatorio.");
                    return;
                }

                if (personaje.length() < 3 || personaje.length() > 40) {
                    mostrarAlerta("El personaje debe tener entre 3 y 40 caracteres.");
                    return;
                }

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

                modificado = dao.modificar(mini);
            }

            if (modificado) {
                mostrarAlerta("Producto modificado exitosamente");
                limpiarVentana();
                listarProductos();
            } else {
                mostrarAlerta("No se encontró el producto");
            }

        } catch (Exception e) {
            mostrarAlerta("Error: " + e.getMessage());
        }
    }

    public void eliminarProducto() {
        try {
            String codigo = txtCodigo.getText().trim();

            if (codigo.isEmpty()) {
                mostrarAlerta("Ingrese el código del producto");
                return;
            }

            Alert confirmacion = new Alert(
                    Alert.AlertType.CONFIRMATION);

            confirmacion.setTitle("Eliminar producto");
            confirmacion.setContentText(
                    "¿Está seguro de eliminar el producto?");

            if (confirmacion.showAndWait()
                    .orElse(ButtonType.CANCEL) != ButtonType.OK) {
                return;
            }

            boolean eliminado = dao.eliminar(codigo);

            if (eliminado) {
                mostrarAlerta("Producto eliminado exitosamente");
                limpiarVentana();
                listarProductos();
            } else {
                mostrarAlerta("No se encontró el producto");
            }

        } catch (Exception e) {
            mostrarAlerta("Error: " + e.getMessage());
        }

    }

    public void seleccionarProducto() {
        Producto producto = tblProductos.getSelectionModel().getSelectedItem();

        if (producto != null) {
            txtCodigo.setText(producto.getCodigo());
            txtNombre.setText(producto.getNombre());
            txtPrecioBase.setText(String.valueOf(producto.getPrecioBase()));
            txtStock.setText(String.valueOf(producto.getStock()));
            cbEstado.setValue(producto.getEstado());
            cbProveedor.setValue(producto.getProveedor());

            if (producto instanceof SetLego) {
                SetLego set = (SetLego) producto;

                cbTipo.setValue("SET");
                txtCantidadPiezas.setText(String.valueOf(set.getCantidadPiezas()));
                txtEdadRecomendada.setText(String.valueOf(set.getEdadRecomendada()));
                txtPersonaje.clear();
                cbRareza.setValue(null);

            } else if (producto instanceof Minifigura) {
                Minifigura mini = (Minifigura) producto;
                cbTipo.setValue("MINIFIGURA");
                txtPersonaje.setText(mini.getPersonaje());
                cbRareza.setValue(mini.getRareza());
                txtCantidadPiezas.clear();
                txtEdadRecomendada.clear();
            }
        }
    }

    public void actualizarCampos() {

        if ("SET".equals(cbTipo.getValue())) {

            txtPersonaje.setDisable(true);
            cbRareza.setDisable(true);

            txtPersonaje.clear();
            cbRareza.setValue(null);

        } else {

            txtPersonaje.setDisable(false);
            cbRareza.setDisable(false);
        }
    }




    public void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Gestión de Productos");
        alerta.setContentText(mensaje);
        alerta.showAndWait();

    }

}
