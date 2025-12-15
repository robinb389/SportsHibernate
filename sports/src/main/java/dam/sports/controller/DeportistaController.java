package dam.sports.controller;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import dam.sports.model.Deporte;
import dam.sports.model.Deportista;
import dam.sports.view.DeportistaView;

public class DeportistaController {

    private SessionFactory sessionFactory;

    public DeportistaController() {
        this.sessionFactory = new Configuration().configure().buildSessionFactory();
    }

    public void listar() {
        try (Session session = sessionFactory.openSession()) {
            List<Deportista> deportistas = session.createQuery("FROM Deportista", Deportista.class).list();
            DeportistaView.mostrarLista(deportistas);
        }
    }

    public void agregar(String nombre, Integer codDeporte) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Deportista deportista = new Deportista(nombre, codDeporte);
            
            if (codDeporte != null) {
                Deporte deporte = session.get(Deporte.class, codDeporte);
                deportista.setDeporte(deporte);
            }
            
            session.save(deportista);
            session.getTransaction().commit();
            System.out.println("Deportista agregado correctamente.");
        } catch (Exception e) {
            System.out.println("Error agregando deportista.");
            e.printStackTrace();
        }
    }

    public void listarPorDeporte(Integer codDeporte) {
        try (Session session = sessionFactory.openSession()) {
            List<Deportista> deportistas = session.createQuery(
                "FROM Deportista d WHERE d.deporte.cod = :codDeporte",
                Deportista.class
            ).setParameter("codDeporte", codDeporte).list();
            
            System.out.println("\n--- DEPORTISTAS POR DEPORTE ---");
            deportistas.forEach(System.out::println);
        }
    }

    public void buscarPorNombre(String nombre) {
        try (Session session = sessionFactory.openSession()) {
            List<Deportista> lista = session.createQuery(
                "FROM Deportista d WHERE LOWER(d.nombre) LIKE LOWER(:nombre)",
                Deportista.class
            ).setParameter("nombre", "%" + nombre + "%").list();
            
            if (lista.isEmpty()) {
                System.out.println("No se encontraron deportistas con ese nombre.");
            } else {
                DeportistaView.mostrarLista(lista);
            }
        }
    }
}
