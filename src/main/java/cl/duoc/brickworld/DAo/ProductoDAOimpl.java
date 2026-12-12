package cl.duoc.brickworld.dao;

import cl.duoc.brickworld.bbdd.ConexionBD;
import cl.duoc.brickworld.modelo.Minifigura;
import cl.duoc.brickworld.modelo.Producto;
import cl.duoc.brickworld.modelo.SetLego;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import cl.duoc.brickworld.modelo.Proveedor;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class ProductoDAOimpl implements ProductoDAO{
    @Override
    public void insertar(Producto producto) throws SQLException {
        String query =
                "INSERT INTO producto " +
                        "(codigo, nombre, precio_base, stock, estado, rut_proveedor, tipo) " +
                        "VALUES (?,?,?,?,?,?,?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {

                ps.setString(1, producto.getCodigo());
                ps.setString(2, producto.getNombre());
                ps.setInt(3, producto.getPrecioBase());
                ps.setInt(4, producto.getStock());
                ps.setString(5, producto.getEstado());
                ps.setString(6, producto.getProveedor().getRut());
                if (producto instanceof SetLego) {
                    ps.setString(7, "SET");
                } else {
                    ps.setString(7,"MINIFIGURA");
                }

                ps.executeUpdate();
                //SI ES SET DE LEGO
                if (producto instanceof SetLego) {
                    SetLego set = (SetLego) producto;
                    String querySet =
                            "INSERT INTO set_lego " +
                                    "(codigo_producto, cantidad_piezas, edad_recomendada) " +
                                    "VALUES (?, ?, ?)";


                    try (PreparedStatement psSet = conexion.prepareStatement(querySet)) {

                        psSet.setString(1, set.getCodigo());
                        psSet.setInt(2, set.getCantidadPiezas());
                        psSet.setInt(3, set.getEdadRecomendada());
                        psSet.executeUpdate();
                    }}
                    //SI ES UAN MINIFIGURA
                if (producto instanceof Minifigura) {
                    Minifigura mini = (Minifigura) producto;

                    String queryMini = "INSERT INTO minifigura " +
                                "(codigo_producto, personaje, rareza) " +
                                "VALUES(?, ?, ?)";

                    try (PreparedStatement psMini = conexion.prepareStatement(queryMini)){
                        psMini.setString(1, mini.getCodigo());
                        psMini.setString(2, mini.getPersonaje());
                        psMini.setString(3, mini.getRareza());

                        psMini.executeUpdate();
                    }}
            }
        }
    @Override
    public List<Producto> listar() throws SQLException {

        List<Producto> productos = new ArrayList<>();

        String query = "SELECT * FROM producto ORDER BY nombre";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            ProveedorDAOimpl proveedorDAOimpl = new ProveedorDAOimpl();
            while (rs.next()) {

                String codigo = rs.getString("codigo");
                String nombre = rs.getString("nombre");
                int precioBase = rs.getInt("precio_base");
                int stock = rs.getInt("stock");
                String estado = rs.getString("estado");
                String tipo = rs.getString("tipo");
                String rutProveedor = rs.getString("rut_proveedor");
                Proveedor proveedor = proveedorDAOimpl.buscarPorRut(rutProveedor);

                if ("SET".equals(tipo)) {
                    String querySet = "SELECT * FROM set_lego WHERE codigo_producto = ?";

                    try (PreparedStatement psSet = conexion.prepareStatement(querySet)) {
                        psSet.setString(1, codigo);
                        try (ResultSet rsSet = psSet.executeQuery()) {
                            if (rsSet.next()) {

                                SetLego set = new SetLego(
                                        codigo,
                                        nombre,
                                        precioBase,
                                        stock,
                                        estado,
                                        proveedor,
                                        rsSet.getInt("cantidad_piezas"),
                                        rsSet.getInt("edad_recomendada"));
                                productos.add(set);}
                        }
                    }
                } else if ("MINIFIGURA".equals(tipo)) {

                    String queryMini = "SELECT * FROM minifigura WHERE codigo_producto = ?";
                    try (PreparedStatement psMini = conexion.prepareStatement(queryMini)) {
                        psMini.setString(1, codigo);

                        try (ResultSet rsMini = psMini.executeQuery()) {
                            if (rsMini.next()) {
                                Minifigura mini = new Minifigura(
                                        codigo,
                                        nombre,
                                        precioBase,
                                        stock,
                                        estado,
                                        proveedor,
                                        rsMini.getString("personaje"),
                                        rsMini.getString("rareza")
                                );

                                productos.add(mini);}
                        }
                    }
                }
            }
        }

        return productos;
    }
    @Override
    public Producto buscarPorCodigo(String codigo) throws SQLException {

        String query = "SELECT * FROM producto WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {

            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    String nombre = rs.getString("nombre");
                    int precioBase = rs.getInt("precio_base");
                    int stock = rs.getInt("stock");
                    String estado = rs.getString("estado");
                    String tipo = rs.getString("tipo");
                    String rutProveedor = rs.getString("rut_proveedor");

                    ProveedorDAOimpl proveedorDAOimpl = new ProveedorDAOimpl();
                    Proveedor proveedor = proveedorDAOimpl.buscarPorRut(rutProveedor);
                    if ("SET".equals(tipo)) {

                        String querySet = "SELECT * FROM set_lego WHERE codigo_producto = ?";

                        try (PreparedStatement psSet = conexion.prepareStatement(querySet)) {
                            psSet.setString(1, codigo);
                            try (ResultSet rsSet = psSet.executeQuery()) {
                                if (rsSet.next()) {
                                    return new SetLego(
                                            codigo,
                                            nombre,
                                            precioBase,
                                            stock,
                                            estado,
                                            proveedor,
                                            rsSet.getInt("cantidad_piezas"),
                                            rsSet.getInt("edad_recomendada"));}
                            }
                        }
                    }

                    if ("MINIFIGURA".equals(tipo)) {

                        String queryMini = "SELECT * FROM minifigura WHERE codigo_producto = ?";

                        try (PreparedStatement psMini = conexion.prepareStatement(queryMini)) {

                            psMini.setString(1, codigo);

                            try (ResultSet rsMini = psMini.executeQuery()) {

                                if (rsMini.next()) {

                                    return new Minifigura(
                                            codigo,
                                            nombre,
                                            precioBase,
                                            stock,
                                            estado,
                                            proveedor,
                                            rsMini.getString("personaje"),
                                            rsMini.getString("rareza")
                                    );
                                }}
                        }
                    }
                }
            }
        }
        return null;
    }
    @Override
    public boolean eliminar(String codigo) throws SQLException {

        String query = "DELETE FROM producto WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        }
    }
    @Override
    public boolean modificar(Producto producto) throws SQLException {

        String query = "UPDATE producto SET " +
                "nombre = ?, precio_base = ?, stock = ?, estado = ?, rut_proveedor = ?, tipo = ? " +
                "WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {
            ps.setString(1, producto.getNombre());
            ps.setInt(2, producto.getPrecioBase());
            ps.setInt(3, producto.getStock());
            ps.setString(4, producto.getEstado());
            ps.setString(5, producto.getProveedor().getRut());
            if (producto instanceof SetLego) {
                ps.setString(6, "SET");
            } else {
                ps.setString(6, "MINIFIGURA");
            }
            ps.setString(7, producto.getCodigo());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                return false;
            }

            if (producto instanceof SetLego) {
                SetLego set = (SetLego) producto;
                String querySet = "UPDATE set_lego SET " +
                        "cantidad_piezas = ?, edad_recomendada = ? " +
                        "WHERE codigo_producto = ?";
                try (PreparedStatement psSet = conexion.prepareStatement(querySet)) {
                    psSet.setInt(1, set.getCantidadPiezas());
                    psSet.setInt(2, set.getEdadRecomendada());
                    psSet.setString(3, set.getCodigo());

                    psSet.executeUpdate();
                }
            } else if (producto instanceof Minifigura) {

                Minifigura mini = (Minifigura) producto;
                String queryMini = "UPDATE minifigura SET " +
                        "personaje = ?, rareza = ? " +
                        "WHERE codigo_producto = ?";
                try (PreparedStatement psMini = conexion.prepareStatement(queryMini)) {
                    psMini.setString(1, mini.getPersonaje());
                    psMini.setString(2, mini.getRareza());
                    psMini.setString(3, mini.getCodigo());

                    psMini.executeUpdate();
                }
            }
            return true;
        }
    }
}


