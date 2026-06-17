package ni.edu.uam.gestion_oficina.modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.openxava.model.Identifiable;

import javax.persistence.Entity;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Rol extends Identifiable {

    private String nombre;

    private String descripcion;
}
