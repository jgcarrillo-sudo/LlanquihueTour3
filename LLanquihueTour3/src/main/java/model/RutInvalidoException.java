package model;

/**
 * Excepcion personalizada para validar el formato del RUT.
 */
public class RutInvalidoException extends Exception {
    private final String valorRechazado;

    public RutInvalidoException(String mensaje) {
        super(mensaje);
        this.valorRechazado = "";
    }

    public RutInvalidoException(String mensaje, String valorRechazado) {
        super(mensaje);
        this.valorRechazado = (valorRechazado == null) ? "" : valorRechazado;
    }

    public String getValorRechazado() {
        return valorRechazado;
    }

    @Override
    public String toString() {
        return "RutInvalidoException{mensaje='" + getMessage() + "', valor='" + valorRechazado + "'}";
    }
}