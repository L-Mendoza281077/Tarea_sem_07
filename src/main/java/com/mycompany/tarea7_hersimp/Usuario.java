package com.mycompany.tarea7_hersimp;

import java.util.ArrayList;

public class Usuario {
    
    private String nombre;
    private ArrayList<Libro> libros;

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }    
    public void agregarLibro(Libro l){
        libros.add(l);
    }    
    
    public void mostrarLibro (){
        System.out.println("Usuario: " + nombre);
        for (Libro l : libros){
            l.mostrarDatos();
        }     
    }
}

