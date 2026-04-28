package co.edu.usco.pw.webparqueadero.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "entrada_vehiculo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Registro de entrada y salida de un vehículo al parqueadero")
public class EntradaVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del registro", example = "1")
    private Long id;

    @NotBlank(message = "La placa es obligatoria")
    @Size(max = 6, message = "La placa no debe superar los 6 caracteres")
    @Pattern(regexp = "^[a-zA-Z0-9]{1,6}$", message = "La placa solo puede contener letras y números")
    @Column(nullable = false, length = 6)
    @Schema(description = "Placa del vehículo (máximo 6 caracteres alfanuméricos)", example = "ABC123")
    private String placa;

    @NotNull(message = "La hora de entrada es obligatoria")
    @Column(nullable = false)
    @Schema(description = "Fecha y hora de entrada del vehículo", example = "2024-11-15T08:30:00")
    private LocalDateTime horaEntrada;

    @Column
    @Schema(description = "Fecha y hora de salida del vehículo (se registra al salir)", example = "2024-11-15T17:00:00")
    private LocalDateTime horaSalida;

    @NotBlank(message = "La ubicación es obligatoria")
    @Column(nullable = false, length = 20)
    @Schema(description = "Ubicación asignada al vehículo dentro del parqueadero", example = "A-2")
    private String ubicacion;

    @NotNull(message = "El tipo de vehículo es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "tipo_vehiculo_id", nullable = false)
    @Schema(description = "Tipo de vehículo")
    private TipoVehiculo tipoVehiculo;

    @Column(nullable = false)
    @Schema(description = "Indica si el vehículo ya salió del parqueadero", example = "false")
    private Boolean activo = true;
}
