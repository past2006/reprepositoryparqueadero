package co.edu.usco.pw.webparqueadero.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Usuario del sistema de parqueadero")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del usuario", example = "1")
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 100)
    @Schema(description = "Nombre completo del usuario", example = "Juan Pérez")
    private String nombre;

    @NotBlank(message = "El username es obligatorio")
    @Column(nullable = false, unique = true, length = 50)
    @Schema(description = "Nombre de usuario para inicio de sesión", example = "jperez")
    private String username;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe ser válido")
    @Column(nullable = false, unique = true, length = 100)
    @Schema(description = "Correo electrónico del usuario", example = "jperez@example.com")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    @Column(nullable = false)
    @Schema(description = "Contraseña encriptada del usuario")
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Schema(description = "Rol del usuario en el sistema", example = "ADMINISTRADOR")
    private Rol rol;

    public enum Rol {
        ADMINISTRADOR, ACOMODADOR, CLIENTE
    }
}
