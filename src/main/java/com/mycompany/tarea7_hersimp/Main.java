    package com.mycompany.tarea7_hersimp;

public class Main {
    public static void main(String[] args) {
        
        Libro l1 = new Libro ("Ciudad y los perros","Vargas llosa");
        
        Usuario u1= new Usuario ("Juan Perez");
        u1.agregarLibro(l1);
        
        Prestamo p = new Prestamo ("Si");
        p.agregarUsuario(u1);
        
        p.mostrarPrestamo();
 
    }
}
