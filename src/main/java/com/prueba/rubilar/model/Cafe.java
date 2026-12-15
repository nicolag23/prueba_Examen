package com.prueba.rubilar.model;

import java.util.List;

public class Cafe extends Bebida {
    public static final List<String> TIPOS_VALIDOS = List.of("Espresso", "Latte", "Capuccino");

    private boolean llevaLeche;
    private String tipoCafe;

    public Cafe(long id, boolean esFria, String descripcion, int volumenMl, double precio,
                boolean llevaLeche, String tipoCafe) {
        super(id, esFria, descripcion, volumenMl, precio);
        setLlevaLeche(llevaLeche);
        setTipoCafe(tipoCafe);
    }

    public boolean isLlevaLeche() {
        return llevaLeche;
    }

    public void setLlevaLeche(boolean llevaLeche) {
        this.llevaLeche = llevaLeche;
    }

    public String getTipoCafe() {
        return tipoCafe;
    }

    public void setTipoCafe(String tipoCafe) {
        if (tipoCafe == null || !TIPOS_VALIDOS.contains(tipoCafe)) {
            throw new IllegalArgumentException("Tipo de café inválido. Opciones: " + TIPOS_VALIDOS);
        }
        this.tipoCafe = tipoCafe;
    }

    @Override
    public String toString() {
        return "Cafe{" +
                "llevaLeche=" + llevaLeche +
                ", tipoCafe='" + tipoCafe + '\'' +
                '}' + super.toString();
    }
}