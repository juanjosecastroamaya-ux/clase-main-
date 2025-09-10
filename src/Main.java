import java.util.Scanner;

// ======= Clases auxiliares =======

class Persona {
    String nombre;
    int edad;

    Persona(String n, int e) {
        nombre = n;
        edad = e;
    }

    void presentarse() {
        System.out.println("Soy " + nombre + " y tengo " + edad + " años.");
    }
}

class Coche {
    String marca;
    int modelo;

    Coche(String m, int mod) {
        marca = m;
        modelo = mod;
    }

    void mostrarInfo() {
        System.out.println("Coche: " + marca + ", modelo " + modelo);
    }
}

class Sistema {
    void iniciar() {
        System.out.println("Cargando sistema...");
        System.out.println("Sistema iniciado con éxito.");
    }
}

class Menu {
    void mostrar() {
        System.out.println("1. Iniciar sesión");
        System.out.println("2. Registrarse");
        System.out.println("3. Salir");
    }
}
