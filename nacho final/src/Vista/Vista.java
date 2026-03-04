package Vista;

import java.util.Scanner;

public class Vista {

    private Scanner sc;

    public Vista() {
        sc = new Scanner(System.in);
    }

    public int mostrarMenu() {
        System.out.println("\n--- TORNEO MMA ---");
        System.out.println("1. Añadir luchador");
        System.out.println("2. Mostrar luchadores");
        System.out.println("3. Simular combate");
        System.out.println("4. Mostrar ranking");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
        return sc.nextInt();
    }

    public String pedirNombre() {
        sc.nextLine();
        System.out.print("Nombre: ");
        return sc.nextLine();
    }

    public int pedirId() {
        System.out.print("ID: ");
        return sc.nextInt();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}