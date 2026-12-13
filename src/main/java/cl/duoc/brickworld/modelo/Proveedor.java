package cl.duoc.brickworld.modelo;

public class Proveedor {

    private String rut;
    private String nombreEmpresa;
    private String telefono;
    private int cantidadProductos;

    public Proveedor() {
    }

    // Constructor para crear proveedores
    public Proveedor(String rut, String nombreEmpresa, String telefono) {
        this.rut = rut;
        this.nombreEmpresa = nombreEmpresa;
        this.telefono = telefono;
    }

    // Constructor para listar proveedores con cantidad de productos
    public Proveedor(String rut, String nombreEmpresa, String telefono, int productos) {
        this.rut = rut;
        this.nombreEmpresa = nombreEmpresa;
        this.telefono = telefono;
        this.cantidadProductos = productos;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getProductos() {
        return cantidadProductos;
    }

    public void setProductos(int productos) {
        this.cantidadProductos = productos;
    }

    @Override
    public String toString() {
        return nombreEmpresa;
    }

}