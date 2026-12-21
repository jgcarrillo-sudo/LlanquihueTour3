package model;

/**
 * Clase base abstracta para categorizar personas del sistema.
 */
public abstract class Persona implements Registrable {
    private Rut rut;
    private String nombre;
    private Direccion direccion;
    private boolean registrado;

    protected Persona() {
        this.rut = new Rut();
        this.direccion = new Direccion();
    }

    protected Persona(Rut rut, String nombre, Direccion direccion) {
        setRut(rut);
        setNombre(nombre);
        setDireccion(direccion);
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = (rut == null) ? new Rut() : rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = (nombre == null) ? "" : nombre.trim();
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = (direccion == null) ? new Direccion() : direccion;
    }

    public boolean isRegistrado() {
        return registrado;
    }

    @Override
    public void registrar() {
        this.registrado = true;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}