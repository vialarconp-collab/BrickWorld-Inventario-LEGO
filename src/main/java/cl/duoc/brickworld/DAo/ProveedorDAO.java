package cl.duoc.brickworld.DAo;

import cl.duoc.brickworld.modelo.Proveedor;

import java.sql.SQLException;
import java.util.List;

public interface ProveedorDAO {

    void insertar(Proveedor proveedor) throws SQLException;

    List<Proveedor> listar() throws SQLException;

    Proveedor buscarPorRut(String rut) throws SQLException;

    boolean modificar(Proveedor proveedor) throws SQLException;

    boolean eliminar(String rut) throws SQLException;
}