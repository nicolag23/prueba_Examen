package com.prueba.rubilar.model;

import java.util.List;

public class Te extends Bebida {
    public static final List<String> VARIEDADES_VALIDAS = List.of("Negro", "Verde", "Rooibos");

    private boolean esOrganico;
    private String variedad;

    public Te(long id, boolean esFria, String descripcion, int volumenMl, double precio,
              boolean esOrganico, String variedad) {
        super(id, esFria, descripcion, volumenMl, precio);
        setEsOrganico(esOrganico);
        setVariedad(variedad);
    }

    public boolean isEsOrganico() {
        return esOrganico;
    }

    public void setEsOrganico(boolean esOrganico) {
        this.esOrganico = esOrganico;
    }

    public String getVariedad() {
        return variedad;
    }

    public void setVariedad(String variedad) {
        if (variedad == null || !VARIEDADES_VALIDAS.contains(variedad)) {
            throw new IllegalArgumentException("Variedad de té inválida. Opciones: " + VARIEDADES_VALIDAS);
        }
        this.variedad = variedad;
    }

    @Override
    public String toString() {
        return "Te{" +
                "esOrganico=" + esOrganico +
                ", variedad='" + variedad + '\'' +
                '}' + super.toString();
    }
}