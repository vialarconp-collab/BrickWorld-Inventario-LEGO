package cl.duoc.brickworld.modelo;

public class Minifigura extends Producto {

    private String personaje, rareza;

    public Minifigura() {
    }

    public Minifigura(String codigo, String nombre, int precioBase,
                      int stock, String estado, Proveedor proveedor,
                      String personaje, String rareza) {

        super(codigo, nombre, precioBase, stock, estado, proveedor);

        setPersonaje(personaje);
        setRareza(rareza);
    }

    public String getPersonaje() {
        return personaje;
    }

    public void setPersonaje(String personaje) {
        this.personaje = personaje;
    }

    public String getRareza() {
        return rareza;
    }

    public void setRareza(String rareza) {
        this.rareza = rareza;
    }

    @Override
    public int calcularValor() {

        if ("Normal".equalsIgnoreCase(rareza)) {
            return getPrecioBase();
        }

        if ("Rara".equalsIgnoreCase(rareza)) {
            return getPrecioBase() + 3000;
        }

        return getPrecioBase() + 8000;
    }

    @Override
    public String getTipo() {
        return "Minifigura";
    }

}
