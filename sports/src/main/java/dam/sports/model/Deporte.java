package dam.sports.model;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "DEPORTES")
public class Deporte {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cod;
    
    private String nombre;
    
    @OneToMany(mappedBy = "deporte")
    private Set<Deportista> deportistas = new HashSet<>();

    public Deporte() {}

    public Deporte(String nombre) {
        this.nombre = nombre;
    }

    public Deporte(int cod, String nombre) {
        this.cod = cod;
        this.nombre = nombre;
    }

    public int getCod() { 
        return cod; 
    }
    
    public String getNombre() { 
        return nombre; 
    }

    public void setCod(int cod) { 
        this.cod = cod; 
    }
    
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    
    public Set<Deportista> getDeportistas() {
        return deportistas;
    }
    
    public void setDeportistas(Set<Deportista> deportistas) {
        this.deportistas = deportistas;
    }

    @Override
    public String toString() {
        return cod + " - " + nombre;
    }
}
