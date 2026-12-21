package model;

/**
 * Guia turistico responsable de rutas y excursiones.
 */
public class GuiaTuristico extends Persona {
    private String idioma;
    private int aniosExperiencia;

    public GuiaTuristico() {
        super();
        this.idioma = "";
    }

    public GuiaTuristico(Rut rut, String nombre, Direccion direccion, String idioma, int aniosExperiencia) {
        super(rut, nombre, direccion);
        setIdioma(idioma);
        setAniosExperiencia(aniosExperiencia);
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = (idioma == null) ? "" : idioma.trim();
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = Math.max(0, aniosExperiencia);
    }

    @Override
    public String mostrarDatos() {
        return "[GUIA] RUT: " + getRut()
                + " | Nombre: " + getNombre()
                + " | Direccion: " + getDireccion()
                + " | Idioma: " + idioma
                + " | Exp.: " + aniosExperiencia + " anos";
    }

    @Override
    public String toString() {
        return mostrarDatos();
    }
}