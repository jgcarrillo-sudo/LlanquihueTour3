package model;

import utils.ValidadorUtils;

/**
 * Objeto de valor que encapsula y valida el RUT.
 */
public class Rut {
    private String valor;

    public Rut() {
        this.valor = "";
    }

    public Rut(String valor) throws RutInvalidoException {
        setValor(valor);
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) throws RutInvalidoException {
        this.valor = ValidadorUtils.normalizarRut(valor);
    }

    @Override
    public String toString() {
        return valor;
    }
}