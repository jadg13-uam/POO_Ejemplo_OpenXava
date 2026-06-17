package ni.edu.uam.gestion_oficina.modelo;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.openxava.model.Identifiable;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Empleado extends Identifiable {

    private String codigoEmpleado;

    private String nombres;

    private String apellidos;

    private LocalDate fechaNacimiento;

    private String sexo;

    private String direccion;

    private String telefono;

    private String correo;

    private LocalDate fechaIngreso;

    private Double salario;

    private Boolean estado;

    @ManyToOne
    @JoinColumn(name="area_id")
    private Area area;

    @ManyToOne
    @JoinColumn(name="cargo_id")
    private Cargo cargo;
}
