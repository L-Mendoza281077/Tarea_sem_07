package com.mycompany.tarea7_hersimp;

public class Libro extends Autor {

    private String nomLibro;

    public Libro(String nomLibro, String nombre) {
        super(nombre);
        this.nomLibro = nomLibro;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Libro: " + nomLibro);
        System.out.println("Autor: " + nombre);
    }
}