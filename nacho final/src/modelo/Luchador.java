package modelo;

public class Luchador {

    private static int contador = 1;

    private int id;
    private String nombre;
    private int victorias;
    private int derrotas;

    public Luchador(String nombre) {
        this.id = contador;
        contador++;
        this.nombre = nombre;
        this.victorias = 0;
        this.derrotas = 0;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVictorias() {
        return victorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void sumarVictoria() {
        victorias++;
    }

    public void sumarDerrota() {
        derrotas++;
    }

    public String mostrarInfo() {
        return "ID: " + id + " | Nombre: " + nombre +
                " | V: " + victorias +
                " | D: " + derrotas;
    }
}