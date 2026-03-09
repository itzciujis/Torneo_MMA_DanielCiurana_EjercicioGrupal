package Controlador;

import modelo.*;
import Vista.Vista;
import java.util.Random;

public class ControladorTorneo {

    private Torneo torneo;
    private Vista vista;
    private boolean salir;

    public ControladorTorneo() {
        torneo = new Torneo();
        vista = new Vista();
        salir = false;

        cargarLuchadoresPredeterminados();
    }

    public void iniciar() {

        while (!salir) {

            int opcion = vista.mostrarMenu();

            switch (opcion) {

                case 1:
                    añadirLuchador();
                    break;

                case 2:
                    mostrarLuchadores();
                    break;

                case 3:
                    simularCombate();
                    break;

                case 4:
                    torneo.mostrarRanking();
                    break;

                case 0:
                    salir = true;
                    break;

                default:
                    vista.mostrarMensaje("Opción incorrecta❌");
            }
        }
    }

    private void cargarLuchadoresPredeterminados() {

        Luchador l1 = new Luchador("Conor\uD83D\uDC2F");
        Luchador l2 = new Luchador("Khabib\uD83E\uDD85");
        Luchador l3 = new Luchador("Adesanya\uD83E\uDD81");
        Luchador l4 = new Luchador("Volkanovski\uD83D\uDEE1\uFE0F\n");
        Luchador l5 = new Luchador("Topuria\uD83D\uDC02");

        torneo.agregarLuchador(l1);
        torneo.agregarLuchador(l2);
        torneo.agregarLuchador(l3);
        torneo.agregarLuchador(l4);
        torneo.agregarLuchador(l5);
    }

    private void añadirLuchador() {
        String nombre = vista.pedirNombre();
        Luchador l = new Luchador(nombre);
        torneo.agregarLuchador(l);
        vista.mostrarMensaje("Luchador añadido correctamente.✅");
    }

    private void mostrarLuchadores() {
        for (Luchador l : torneo.getLuchadores()) {
            vista.mostrarMensaje(l.mostrarInfo());
        }
    }

    private void simularCombate() {

        mostrarLuchadores();

        int id1 = vista.pedirId();
        int id2 = vista.pedirId();

        Luchador l1 = torneo.buscarPorId(id1);
        Luchador l2 = torneo.buscarPorId(id2);

        if (l1 != null && l2 != null && l1 != l2) {

            Random r = new Random();
            int resultado = r.nextInt(2);

            if (resultado == 0) {
                l1.sumarVictoria();
                l2.sumarDerrota();
                vista.mostrarMensaje("Ganador: " + l1.getNombre() + "\uD83C\uDFC6");
            } else {
                l2.sumarVictoria();
                l1.sumarDerrota();
                vista.mostrarMensaje("Ganador: " + l2.getNombre() + "\uD83C\uDFC6");
            }

        } else {
            vista.mostrarMensaje("IDs no válidos.❌");
        }
    }
}