package Vista;

import java.util.Scanner;

public class Vista {

    private Scanner sc;

    public Vista() {
        sc = new Scanner(System.in);
    }

    public int mostrarMenu() {
        System.out.println("--- TORNEO MMA ---");
        System.out.println("1. Añadir luchador➕");
        System.out.println("2. Mostrar luchadores\uD83D\uDC40");
        System.out.println("3. Combate\uD83E\uDD4A");
        System.out.println("4. Mostrar ranking\uD83C\uDFC6");
        System.out.println("0. Salir\uD83D\uDEAA");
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