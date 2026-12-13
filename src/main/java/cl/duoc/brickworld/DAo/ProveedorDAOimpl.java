package cl.duoc.brickworld.dao;

import cl.duoc.brickworld.bbdd.ConexionBD;
import cl.duoc.brickworld.modelo.Proveedor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAOimpl implements ProveedorDAO {
    @Override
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
    @Override
    public List<Proveedor> listar() throws SQLException {

        List<Proveedor> proveedores = new ArrayList<>();

        String query =
                "SELECT p.rut, p.nombre_empresa, p.telefono, " +
                        "COUNT(pr.codigo) AS productos " +
                        "FROM proveedor p " +
                        "LEFT JOIN producto pr ON p.rut = pr.rut_proveedor " +
                        "GROUP BY p.rut, p.nombre_empresa, p.telefono " +
                        "ORDER BY p.nombre_empresa";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                proveedores.add(new Proveedor(
                        rs.getString("rut"),
                        rs.getString("nombre_empresa"),
                        rs.getString("telefono"),
                        rs.getInt("productos")
                ));
            }
        }

        return proveedores;
    }
    @Override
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
    @Override
    public boolean eliminar(String rut) throws SQLException {
        String query = "DELETE FROM proveedor WHERE rut=?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {

            ps.setString(1, rut);

            int filas = ps.executeUpdate();
            return filas > 0;
        }
    }
    @Override
    public Proveedor buscarPorRut(String rut) throws SQLException {

        String query = "SELECT * FROM proveedor WHERE rut = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {

            ps.setString(1, rut);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Proveedor(
                            rs.getString("rut"),
                            rs.getString("nombre_empresa"),
                            rs.getString("telefono")
                    );
                }
            }
        }

        return null;
    }
}
