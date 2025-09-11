import java.util.Scanner;

public class Trabajo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Ejemplo 1 - Hola Mundo");
            System.out.println("2. Ejemplo 2 - Suma simple");
            System.out.println("3. Ejemplo 3 - Método auxiliar (mensaje)");
            System.out.println("4. Ejemplo 4 - Método auxiliar (multiplicar)");
            System.out.println("5. Ejemplo 5 - Orientado a objetos (Persona)");
            System.out.println("6. Ejemplo 6 - Orientado a objetos (Coche)");
            System.out.println("7. Ejemplo 7 - Controlador (Sistema)");
            System.out.println("8. Ejemplo 8 - Controlador (Menú)");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    ejemplo1();
                    break;
                case 2:
                    ejemplo2();
                    break;
                case 3:
                    ejemplo3();
                    break;
                case 4:
                    ejemplo4();
                    break;
                case 5:
                    ejemplo5();
                    break;
                case 6:
                    ejemplo6();
                    break;
                case 7:
                    ejemplo7();
                    break;
                case 8:
                    ejemplo8();
                    break;
                case 9:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 9);

        sc.close();
    }


    static void ejemplo1() {
        System.out.println("Hola mundo");
    }


    static void ejemplo2() {
        int a = 5, b = 3;
        System.out.println("Suma: " + (a + b));
    }


    static void ejemplo3() {
        mostrarMensaje();
    }
    static void mostrarMensaje() {
        System.out.println("Bienvenido al programa");
    }


    static void ejemplo4() {
        int resultado = multiplicar(4, 6);
        System.out.println("Resultado: " + resultado);
    }
    static int multiplicar(int x, int y) {
        return x * y;
    }


    static void ejemplo5() {
        Persona p = new Persona("Ana", 22);
        p.presentarse();
    }


    static void ejemplo6() {
        Coche c = new Coche("Toyota", 2023);
        c.mostrarInfo();
    }


    static void ejemplo7() {
        Sistema sistema = new Sistema();
        sistema.iniciar();
    }


    static void ejemplo8() {
        Menu menu = new Menu();
        menu.mostrar();
    }
}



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

