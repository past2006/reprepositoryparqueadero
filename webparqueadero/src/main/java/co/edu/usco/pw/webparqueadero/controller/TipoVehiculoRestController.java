package co.edu.usco.pw.webparqueadero.controller;

import co.edu.usco.pw.webparqueadero.model.TipoVehiculo;
import co.edu.usco.pw.webparqueadero.service.TipoVehiculoService;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-vehiculo")
@Tag(name = "Tipos de Vehículo", description = "API para gestionar los tipos de vehículos permitidos en el parqueadero")
public class TipoVehiculoRestController {

    @Autowired
    private TipoVehiculoService tipoVehiculoService;

    @GetMapping
    @Operation(
        summary = "Listar todos los tipos de vehículo",
        description = "Retorna la lista de todos los tipos de vehículo registrados. Accesible por todos los roles."
    )
    @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente",
        content = @Content(array = @ArraySchema(schema = @Schema(implementation = TipoVehiculo.class))))
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','ACOMODADOR','CLIENTE')")
    public ResponseEntity<List<TipoVehiculo>> listarTodos() {
        return ResponseEntity.ok(tipoVehiculoService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtener tipo de vehículo por ID",
        description = "Busca y retorna un tipo de vehículo específico por su ID."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tipo encontrado exitosamente",
            content = @Content(schema = @Schema(implementation = TipoVehiculo.class))),
        @ApiResponse(responseCode = "404", description = "Tipo de vehículo no encontrado")
    })
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','ACOMODADOR','CLIENTE')")
    public ResponseEntity<TipoVehiculo> obtenerPorId(
            @Parameter(description = "ID del tipo de vehículo", required = true, example = "1")
            @PathVariable Long id) {
        return tipoVehiculoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Crear tipo de vehículo",
        description = "Registra un nuevo tipo de vehículo en el sistema. Solo ADMINISTRADOR."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Tipo creado exitosamente",
            content = @Content(schema = @Schema(implementation = TipoVehiculo.class))),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "403", description = "Sin permisos suficientes")
    })
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<TipoVehiculo> crear(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Datos del nuevo tipo de vehículo", required = true)
            @Valid @RequestBody TipoVehiculo tipoVehiculo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tipoVehiculoService.crear(tipoVehiculo));
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualizar tipo de vehículo",
        description = "Actualiza los datos de un tipo de vehículo existente. Solo ADMINISTRADOR."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tipo actualizado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Tipo de vehículo no encontrado"),
        @ApiResponse(responseCode = "403", description = "Sin permisos suficientes")
    })
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<TipoVehiculo> actualizar(
            @Parameter(description = "ID del tipo de vehículo a actualizar", required = true, example = "1")
            @PathVariable Long id,
            @Valid @RequestBody TipoVehiculo tipoVehiculo) {
        try {
            return ResponseEntity.ok(tipoVehiculoService.actualizar(id, tipoVehiculo));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Eliminar tipo de vehículo",
        description = "Elimina un tipo de vehículo del sistema. Solo ADMINISTRADOR."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Tipo eliminado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Tipo de vehículo no encontrado"),
        @ApiResponse(responseCode = "403", description = "Sin permisos suficientes")
    })
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del tipo de vehículo a eliminar", required = true, example = "1")
            @PathVariable Long id) {
        try {
            tipoVehiculoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
