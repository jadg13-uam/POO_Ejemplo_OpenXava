package ni.edu.uam.gestion_oficina.modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.openxava.annotations.Password;
import org.openxava.model.Identifiable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario extends Identifiable{
    private String username;

    @Password

    private String password;

    private Boolean estado;

    private LocalDateTime fechaCreacion;

    @OneToOne
    @JoinColumn(name="empleado_id")
    private Empleado empleado;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name="usuario_rol",
            joinColumns=@JoinColumn(name="usuario_id"),
            inverseJoinColumns=@JoinColumn(name="rol_id")
    )
    private Set<Rol> roles;

    @PrePersist
    @PreUpdate
    private void hashearPassword() {
        // Solo hashea si la contraseña no está ya hasheada
        if (this.password != null && !this.password.startsWith("$2a$")) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            this.password = encoder.encode(this.password);
        }
    }
}
