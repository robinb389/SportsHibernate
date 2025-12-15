package dam.sports.view;

import java.util.List;

import dam.sports.model.Deporte;

public class DeporteView {

    public static void mostrarLista(List<Deporte> deportes) {
        System.out.println("\n--- LISTA DE DEPORTES ---");
        for (Deporte d : deportes) {
            System.out.println(d);
        }
    }
}
