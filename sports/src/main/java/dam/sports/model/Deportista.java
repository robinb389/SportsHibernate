package dam.sports.model;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "DEPORTISTAS")
public class Deportista {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cod;
    
    private String nombre;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "COD_DEPORTE")
    private Deporte deporte;

    public Deportista() {}

    public Deportista(String nombre, Integer codDeporte) {
        this.nombre = nombre;
    }

    public Deportista(int cod, String nombre, Integer codDeporte, String nombreDeporte) {
        this.cod = cod;
        this.nombre = nombre;
    }

    public int getCod() { 
        return cod; 
    }
    
    public String getNombre() { 
        return nombre; 
    }
    
    public Integer getCodDeporte() { 
        return deporte != null ? deporte.getCod() : null; 
    }
    
    public String getNombreDeporte() { 
        return deporte != null ? deporte.getNombre() : null; 
    }
    
    public Deporte getDeporte() {
        return deporte;
    }

    public void setCod(int cod) { 
        this.cod = cod; 
    }
    
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    
    public void setCodDeporte(Integer codDeporte) { 
        
    }
    
    public void setNombreDeporte(String nombreDeporte) { 
        
    }
    
    public void setDeporte(Deporte deporte) {
        this.deporte = deporte;
    }

    @Override
    public String toString() {
        return cod + " - " + nombre +
            (deporte != null ? " (Deporte: " + deporte.getNombre() + ")" : " (Sin deporte)");
    }
}
