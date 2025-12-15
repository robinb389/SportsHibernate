package dam.sports.controller;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import dam.sports.model.Deporte;
import dam.sports.view.DeporteView;

public class DeporteController {

    private SessionFactory sessionFactory;

    public DeporteController() {
        this.sessionFactory = new Configuration().configure().buildSessionFactory();
    }

    public void listar() {
        try (Session session = sessionFactory.openSession()) {
            List<Deporte> deportes = session.createQuery("FROM Deporte", Deporte.class).list();
            DeporteView.mostrarLista(deportes);
        }
    }

    public void agregar(String nombre) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Deporte deporte = new Deporte(nombre);
            session.save(deporte);
            session.getTransaction().commit();
            System.out.println("Deporte añadido correctamente.");
        } catch (Exception e) {
            System.out.println("Error añadiendo deporte.");
            e.printStackTrace();
        }
    }

    public void listarSinDeportistas() {
        try (Session session = sessionFactory.openSession()) {
            List<Deporte> deportes = session.createQuery(
                "FROM Deporte d WHERE d.deportistas IS EMPTY", Deporte.class
            ).list();
            System.out.println("\n--- DEPORTES SIN DEPORTISTAS ---");
            deportes.forEach(System.out::println);
        }
    }
}
