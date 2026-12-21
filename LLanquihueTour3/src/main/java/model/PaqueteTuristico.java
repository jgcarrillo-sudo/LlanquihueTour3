package model;

/**
 * Define un paquete turistico con itinerario, horario y precio.
 */
public class PaqueteTuristico implements Registrable {
    private String codigo;
    private String titulo;
    private String horario;
    private double precio;
    private Rut rutGuiaAsignado;
    private boolean registrado;

    public PaqueteTuristico() {
        this.codigo = "";
        this.titulo = "";
        this.horario = "";
        this.rutGuiaAsignado = new Rut();
    }

    public PaqueteTuristico(String codigo, String titulo, String horario, double precio, Rut rutGuiaAsignado) {
        setCodigo(codigo);
        setTitulo(titulo);
        setHorario(horario);
        setPrecio(precio);
        setRutGuiaAsignado(rutGuiaAsignado);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = (codigo == null) ? "" : codigo.trim().toUpperCase();
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = (titulo == null) ? "" : titulo.trim();
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = (horario == null) ? "" : horario.trim();
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = Math.max(0.0, precio);
    }

    public Rut getRutGuiaAsignado() {
        return rutGuiaAsignado;
    }

    public void setRutGuiaAsignado(Rut rutGuiaAsignado) {
        this.rutGuiaAsignado = (rutGuiaAsignado == null) ? new Rut() : rutGuiaAsignado;
    }

    @Override
    public void registrar() {
        this.registrado = true;
    }

    public boolean isRegistrado() {
        return registrado;
    }

    @Override
    public String mostrarDatos() {
        return "[PAQUETE] Codigo: " + codigo
                + " | Titulo: " + titulo
                + " | Horario: " + horario
                + " | Precio: $" + precio
                + " | RUT Guia: " + rutGuiaAsignado;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}