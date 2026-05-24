package com.mycompany.tarea7_hersimp;

import java.util.ArrayList;

public class Prestamo {

    private String nombre;
    private ArrayList<Usuario> usuarios;

    public Prestamo(String nombre) {
        this.nombre = nombre;
        this.usuarios = new ArrayList<>();
    }
    
    public void agregarUsuario(Usuario u){
        usuarios.add(u);
    }
    
    public void mostrarPrestamo (){
        System.out.println("Prestamo: " + nombre);
        for (Usuario u: usuarios){
            u.mostrarLibro();
        }
    }
}
