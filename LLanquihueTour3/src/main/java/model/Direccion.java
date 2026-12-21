package model;

/**
 * Composicion de direccion para personas, proveedores y unidades.
 */
public class Direccion {
    private String calle;
    private String comuna;

    public Direccion() {
        this.calle = "";
        this.comuna = "";
    }

    public Direccion(String calle, String comuna) {
        setCalle(calle);
        setComuna(comuna);
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = (calle == null) ? "" : calle.trim();
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = (comuna == null) ? "" : comuna.trim();
    }

    @Override
    public String toString() {
        return calle + ", " + comuna;
    }
}