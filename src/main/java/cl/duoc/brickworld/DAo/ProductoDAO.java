package cl.duoc.brickworld.dao;

import cl.duoc.brickworld.modelo.Producto;
import java.sql.SQLException;
import java.util.List;

public interface ProductoDAO {

    void insertar(Producto producto) throws SQLException;

    List<Producto> listar() throws SQLException;

    Producto buscarPorCodigo(String codigo) throws SQLException;

    boolean modificar(Producto producto) throws SQLException;

    boolean eliminar(String codigo) throws SQLException;
}