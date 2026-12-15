package com.prueba.rubilar.model;

public abstract class Bebida {
    private long id;
    private boolean esFria;
    private String descripcion;
    private int volumenMl;
    private double precio;

    public Bebida(long id, boolean esFria, String descripcion, int volumenMl, double precio) {
        this.id = id;
        this.esFria = esFria;
        setDescripcion(descripcion);
        setVolumenMl(volumenMl);
        setPrecio(precio);
    }

    public String getTamano() {
        if (volumenMl < 250) {
            return "Pequeño";
        } else if (volumenMl < 400) {
            return "Mediano";
        } else {
            return "Grande";
        }
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public boolean isEsFria() {
        return esFria;
    }

    public void setEsFria(boolean esFria) {
        this.esFria = esFria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        this.descripcion = descripcion.trim();
    }

    public int getVolumenMl() {
        return volumenMl;
    }

    public void setVolumenMl(int volumenMl) {
        if (volumenMl <= 0) {
            throw new IllegalArgumentException("El volumen en ml debe ser mayor a 0.");
        }
        this.volumenMl = volumenMl;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        }
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Bebida{" +
                "id=" + id +
                ", esFria=" + esFria +
                ", descripcion='" + descripcion + '\'' +
                ", volumenMl=" + volumenMl +
                ", precio=" + precio +
                '}';
    }
}