package cl.duoc.brickworld.modelo;

public class SetLego extends Producto {

    private int cantidadPiezas, edadRecomendada;

    public SetLego() {
    }

    public SetLego(String codigo, String nombre, int precioBase,
                   int stock, String estado, Proveedor proveedor,
                   int cantidadPiezas, int edadRecomendada) {

        super(codigo, nombre, precioBase, stock, estado, proveedor);

        setCantidadPiezas(cantidadPiezas);
        setEdadRecomendada(edadRecomendada);
    }

    public int getCantidadPiezas() {
        return cantidadPiezas;
    }

    public void setCantidadPiezas(int cantidadPiezas) {
        this.cantidadPiezas = cantidadPiezas;
    }

    public int getEdadRecomendada() {
        return edadRecomendada;
    }

    public void setEdadRecomendada(int edadRecomendada) {
        this.edadRecomendada = edadRecomendada;
    }

    @Override
    public int calcularValor() {

        if (cantidadPiezas >= 100 && cantidadPiezas <= 499) {
            return getPrecioBase();
        }

        if (cantidadPiezas >= 500 && cantidadPiezas <= 1500) {
            return getPrecioBase() + 5000;
        }

        return getPrecioBase() + 10000;
    }

    @Override
    public String getTipo() {
        return "Set LEGO";
    }
}
