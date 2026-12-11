package cl.duoc.brickworld.modelo;

import cl.duoc.brickworld.interfaz.Valorable;


public abstract class Producto implements Valorable {

    private String codigo, nombre;
    private int precioBase, stock;
    private String estado;
    private Proveedor proveedor;

    public Producto() {
    }

    public Producto(String codigo, String nombre, int precioBase, int stock, String estado, Proveedor proveedor) {
        setCodigo(codigo);
        setNombre(nombre);
        setPrecioBase(precioBase);
        setStock(stock);
        setEstado(estado);
        setProveedor(proveedor);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        this.precioBase = precioBase;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public int calcularValorTotal() {
        return calcularValor() * stock;
    }

    @Override
    public abstract int calcularValor();

    public abstract String getTipo();

    @Override
    public String toString() {
        return nombre + " (" + getTipo() + ")";
    }
}

