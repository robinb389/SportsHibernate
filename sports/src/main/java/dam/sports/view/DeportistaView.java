package dam.sports.view;

import java.util.List;

import dam.sports.model.Deportista;

public class DeportistaView {

    public static void mostrarLista(List<Deportista> deportistas) {
        System.out.println("\n--- LISTA DE DEPORTISTAS ---");
        for (Deportista d : deportistas) {
            System.out.println(d);
        }
    }
}
