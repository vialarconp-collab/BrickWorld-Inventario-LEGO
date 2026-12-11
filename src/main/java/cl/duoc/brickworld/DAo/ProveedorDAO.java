package cl.duoc.brickworld.DAo;

import cl.duoc.brickworld.bbdd.ConexionBD;
import cl.duoc.brickworld.modelo.Proveedor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO {
    public void insertar(Proveedor proveedor)
            throws SQLException {

        String query = "INSERT INTO proveedor "
                + "(rut, nombre_empresa, telefono) "
                + "VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {

            ps.setString(1, proveedor.getRut());
            ps.setString(2, proveedor.getNombreEmpresa());
            ps.setString(3, proveedor.getTelefono());

            ps.executeUpdate();
        }
    }

    public List<Proveedor> listar() throws SQLException {

        List<Proveedor> proveedores = new ArrayList<>();

        String query = "SELECT * FROM proveedor";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                proveedores.add(new Proveedor(
                        rs.getString("rut"),
                        rs.getString("nombre_empresa"),
                        rs.getString("telefono")
                ));
            }
        }

        return proveedores;
    }
    public boolean modificar(Proveedor proveedor)
            throws SQLException {

        String query = "UPDATE proveedor SET "
                + "nombre_empresa=?, telefono=? WHERE rut=?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {

            ps.setString(1, proveedor.getNombreEmpresa());
            ps.setString(2, proveedor.getTelefono());
            ps.setString(3, proveedor.getRut());

            int filas = ps.executeUpdate();

            return filas > 0;
        }
    }
    public boolean eliminar(String rut) throws SQLException {
        String query = "DELETE FROM proveedor WHERE rut=?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {

            ps.setString(1, rut);

            int filas = ps.executeUpdate();
            return filas > 0;
        }
    }
}
