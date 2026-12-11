package cl.duoc.brickworld.modelo;

public class Proveedor {

    private String rut, nombreEmpresa, telefono;

    public Proveedor() {
    }

    public Proveedor(String rut, String nombreEmpresa, String telefono) {
        setRut(rut);
        setNombreEmpresa(nombreEmpresa);
        setTelefono(telefono);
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

    @Override
    public String toString() {
        return nombreEmpresa;
    }
}
