package co.edu.usco.pw.webparqueadero.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "tipo_vehiculo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Tipo de vehículo que puede ingresar al parqueadero")
public class TipoVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del tipo de vehículo", example = "1")
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    @Schema(description = "Nombre del tipo de vehículo", example = "Automóvil")
    private String nombre;

    @Column(length = 200)
    @Schema(description = "Descripción del tipo de vehículo", example = "Vehículo de 4 ruedas para uso personal")
    private String descripcion;
}
