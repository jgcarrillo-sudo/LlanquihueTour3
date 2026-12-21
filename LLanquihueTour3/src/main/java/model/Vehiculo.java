package model;

/**
 * Unidad de transporte operativa asociada a un responsable.
 */
public class Vehiculo implements Registrable {
    private String patente;
    private String modelo;
    private int capacidadPasajeros;
    private Rut rutResponsable;
    private boolean registrado;

    public Vehiculo() {
        this.patente = "";
        this.modelo = "";
        this.rutResponsable = new Rut();
    }

    public Vehiculo(String patente, String modelo, int capacidadPasajeros, Rut rutResponsable) {
        setPatente(patente);
        setModelo(modelo);
        setCapacidadPasajeros(capacidadPasajeros);
        setRutResponsable(rutResponsable);
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = (patente == null) ? "" : patente.trim().toUpperCase();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = (modelo == null) ? "" : modelo.trim();
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = Math.max(1, capacidadPasajeros);
    }

    public Rut getRutResponsable() {
        return rutResponsable;
    }

    public void setRutResponsable(Rut rutResponsable) {
        this.rutResponsable = (rutResponsable == null) ? new Rut() : rutResponsable;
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
        return "[VEHICULO] Patente: " + patente
                + " | Modelo: " + modelo
                + " | Capacidad: " + capacidadPasajeros + " pax"
                + " | RUT Resp.: " + rutResponsable;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}