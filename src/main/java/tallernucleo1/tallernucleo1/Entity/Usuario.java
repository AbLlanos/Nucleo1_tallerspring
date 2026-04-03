package tallernucleo1.tallernucleo1.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracterés")
    private String nombre;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(min = 10, message = "El teléfono debe tener 10 números")
    private String telefono;

    @NotBlank(message = "El email es obligatorio")
    @Column(unique = true)
    @Email(message = "El formato del email es incorrecto")
    private String email;

    @NotBlank(message = "La contraseña es obligatorio")
    @Size(min = 6, max = 100, message = "La contraseña debe tener entre 6 y 100 caracterés")
    private String password;

    @NotBlank(message = "El rol es obligatorio")
    private String rol;







}
