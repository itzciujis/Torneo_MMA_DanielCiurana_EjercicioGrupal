package modelo;

import java.util.ArrayList;

public class Torneo {

    private ArrayList<Luchador> luchadores;

    public Torneo() {
        luchadores = new ArrayList<>();
    }

    public void agregarLuchador(Luchador l) {
        luchadores.add(l);
    }

    public ArrayList<Luchador> getLuchadores() {
        return luchadores;
    }

    public Luchador buscarPorId(int id) {
        for (int i = 0; i < luchadores.size(); i++) {
            if (luchadores.get(i).getId() == id) {
                return luchadores.get(i);
            }
        }
        return null;
    }

    public void mostrarRanking() {

        for (int i = 0; i < luchadores.size(); i++) {
            for (int j = 0; j < luchadores.size() - 1; j++) {
                if (luchadores.get(j).getVictorias() < luchadores.get(j + 1).getVictorias()) {

                    Luchador aux = luchadores.get(j);
                    luchadores.set(j, luchadores.get(j + 1));
                    luchadores.set(j + 1, aux);
                }
            }
        }

        for (Luchador l : luchadores) {
            System.out.println(l.mostrarInfo());
        }
    }
}