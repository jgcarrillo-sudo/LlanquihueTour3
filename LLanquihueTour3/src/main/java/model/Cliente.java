package model;

/**
 * Cliente registrado para reservas de tours.
 */
public class Cliente extends Persona {
    private String correo;
    private String telefono;

    public Cliente() {
        super();
        this.correo = "";
        this.telefono = "";
    }

    public Cliente(Rut rut, String nombre, Direccion direccion, String correo, String telefono) {
        super(rut, nombre, direccion);
        setCorreo(correo);
        setTelefono(telefono);
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = (correo == null) ? "" : correo.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = (telefono == null) ? "" : telefono.trim();
    }

    @Override
    public String mostrarDatos() {
        return "[CLIENTE] RUT: " + getRut()
                + " | Nombre: " + getNombre()
                + " | Direccion: " + getDireccion()
                + " | Correo: " + correo
                + " | Tel: " + telefono;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}