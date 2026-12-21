package model;

/**
 * Proveedor externo (transporte, alojamiento o gastronomia).
 */
public class Proveedor extends Persona {
    private String rubro;
    private double tarifaBase;

    public Proveedor() {
        super();
        this.rubro = "";
    }

    public Proveedor(Rut rut, String nombre, Direccion direccion, String rubro, double tarifaBase) {
        super(rut, nombre, direccion);
        setRubro(rubro);
        setTarifaBase(tarifaBase);
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        this.rubro = (rubro == null) ? "" : rubro.trim();
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        this.tarifaBase = Math.max(0.0, tarifaBase);
    }

    @Override
    public String mostrarDatos() {
        return "[PROVEEDOR] RUT: " + getRut()
                + " | Nombre: " + getNombre()
                + " | Direccion: " + getDireccion()
                + " | Rubro: " + rubro
                + " | Tarifa base: $" + tarifaBase;
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}