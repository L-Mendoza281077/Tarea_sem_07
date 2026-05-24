package com.mycompany.tarea7_hersimp;

public abstract class Autor {

    protected String nombre;

    public Autor(String nombre) {
        this.nombre = nombre;
    }
    public abstract void mostrarDatos();
}
