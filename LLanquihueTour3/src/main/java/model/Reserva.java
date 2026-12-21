package model;

/**
 * Reserva estructurada que vincula un cliente, un paquete y cantidad de cupos.
 */
public class Reserva implements Registrable {
    private String folio;
    private Rut rutCliente;
    private String codigoPaquete;
    private int cupos;
    private double totalEstimado;
    private boolean registrado;

    public Reserva() {
        this.folio = "";
        this.rutCliente = new Rut();
        this.codigoPaquete = "";
    }

    public Reserva(String folio, Rut rutCliente, String codigoPaquete, int cupos, double precioUnitario) {
        setFolio(folio);
        setRutCliente(rutCliente);
        setCodigoPaquete(codigoPaquete);
        setCupos(cupos);
        this.totalEstimado = this.cupos * Math.max(0.0, precioUnitario);
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = (folio == null) ? "" : folio.trim().toUpperCase();
    }

    public Rut getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(Rut rutCliente) {
        this.rutCliente = (rutCliente == null) ? new Rut() : rutCliente;
    }

    public String getCodigoPaquete() {
        return codigoPaquete;
    }

    public void setCodigoPaquete(String codigoPaquete) {
        this.codigoPaquete = (codigoPaquete == null) ? "" : codigoPaquete.trim().toUpperCase();
    }

    public int getCupos() {
        return cupos;
    }

    public void setCupos(int cupos) {
        this.cupos = Math.max(1, cupos);
    }

    public double getTotalEstimado() {
        return totalEstimado;
    }

    public void setTotalEstimado(double totalEstimado) {
        this.totalEstimado = Math.max(0.0, totalEstimado);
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
        return "[RESERVA] Folio: " + folio
                + " | RUT Cliente: " + rutCliente
                + " | Paquete: " + codigoPaquete
                + " | Cupos: " + cupos
                + " | Total: $" + totalEstimado;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}