package co.edu.usco.pw.webparqueadero.controller;

import co.edu.usco.pw.webparqueadero.model.EntradaVehiculo;
import co.edu.usco.pw.webparqueadero.service.EntradaVehiculoService;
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
import java.util.Map;

@RestController
@RequestMapping("/api/entradas")
@Tag(name = "Entradas de Vehículos", description = "API para gestionar las entradas y salidas de vehículos del parqueadero")
public class EntradaVehiculoRestController {

    @Autowired
    private EntradaVehiculoService entradaVehiculoService;

    @GetMapping
    @Operation(
        summary = "Listar todas las entradas",
        description = "Retorna la lista completa de registros de entrada de vehículos. Accesible por todos los roles."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = EntradaVehiculo.class)))),
        @ApiResponse(responseCode = "401", description = "No autenticado")
    })
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','ACOMODADOR','CLIENTE')")
    public ResponseEntity<List<EntradaVehiculo>> listarTodas() {
        return ResponseEntity.ok(entradaVehiculoService.listarTodas());
    }

    @GetMapping("/activas")
    @Operation(
        summary = "Listar entradas activas",
        description = "Retorna solo los vehículos que actualmente están en el parqueadero (sin hora de salida)."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista de vehículos activos obtenida exitosamente"),
        @ApiResponse(responseCode = "401", description = "No autenticado")
    })
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','ACOMODADOR','CLIENTE')")
    public ResponseEntity<List<EntradaVehiculo>> listarActivas() {
        return ResponseEntity.ok(entradaVehiculoService.listarActivas());
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtener entrada por ID",
        description = "Busca y retorna un registro de entrada específico por su ID."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Entrada encontrada exitosamente",
            content = @Content(schema = @Schema(implementation = EntradaVehiculo.class))),
        @ApiResponse(responseCode = "404", description = "Entrada no encontrada"),
        @ApiResponse(responseCode = "401", description = "No autenticado")
    })
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','ACOMODADOR','CLIENTE')")
    public ResponseEntity<EntradaVehiculo> obtenerPorId(
            @Parameter(description = "ID del registro de entrada", required = true, example = "1")
            @PathVariable Long id) {
        return entradaVehiculoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
        summary = "Registrar entrada de vehículo",
        description = "Crea un nuevo registro de entrada de vehículo. Solo disponible para ADMINISTRADOR."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Entrada registrada exitosamente",
            content = @Content(schema = @Schema(implementation = EntradaVehiculo.class))),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "403", description = "Sin permisos suficientes")
    })
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<EntradaVehiculo> crear(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Datos de la entrada del vehículo a registrar", required = true)
            @Valid @RequestBody EntradaVehiculo entrada) {
        EntradaVehiculo nueva = entradaVehiculoService.crear(entrada);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualizar registro de entrada",
        description = "Actualiza completamente un registro de entrada. Solo disponible para ADMINISTRADOR."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Registro actualizado exitosamente",
            content = @Content(schema = @Schema(implementation = EntradaVehiculo.class))),
        @ApiResponse(responseCode = "404", description = "Entrada no encontrada"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "403", description = "Sin permisos suficientes")
    })
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<EntradaVehiculo> actualizar(
            @Parameter(description = "ID del registro a actualizar", required = true, example = "1")
            @PathVariable Long id,
            @Valid @RequestBody EntradaVehiculo entrada) {
        try {
            return ResponseEntity.ok(entradaVehiculoService.actualizar(id, entrada));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/ubicacion")
    @Operation(
        summary = "Actualizar ubicación del vehículo",
        description = "Actualiza solo la ubicación de un vehículo. Disponible para ADMINISTRADOR y ACOMODADOR."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Ubicación actualizada exitosamente"),
        @ApiResponse(responseCode = "404", description = "Entrada no encontrada"),
        @ApiResponse(responseCode = "403", description = "Sin permisos suficientes")
    })
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','ACOMODADOR')")
    public ResponseEntity<EntradaVehiculo> actualizarUbicacion(
            @Parameter(description = "ID del registro", required = true, example = "1")
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Objeto con la nueva ubicación", required = true)
            @RequestBody Map<String, String> body) {
        try {
            String nuevaUbicacion = body.get("ubicacion");
            if (nuevaUbicacion == null || nuevaUbicacion.isBlank()) {
                return ResponseEntity.badRequest().build();
            }
            return ResponseEntity.ok(entradaVehiculoService.actualizarUbicacion(id, nuevaUbicacion));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/salida")
    @Operation(
        summary = "Registrar salida del vehículo",
        description = "Registra la hora de salida del vehículo y lo marca como inactivo. Solo ADMINISTRADOR."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Salida registrada exitosamente"),
        @ApiResponse(responseCode = "404", description = "Entrada no encontrada"),
        @ApiResponse(responseCode = "403", description = "Sin permisos suficientes")
    })
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<EntradaVehiculo> registrarSalida(
            @Parameter(description = "ID del registro de entrada del vehículo", required = true, example = "1")
            @PathVariable Long id) {
        try {
            return ResponseEntity.ok(entradaVehiculoService.registrarSalida(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Eliminar registro de entrada",
        description = "Elimina permanentemente un registro de entrada. Solo disponible para ADMINISTRADOR."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Registro eliminado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Entrada no encontrada"),
        @ApiResponse(responseCode = "403", description = "Sin permisos suficientes")
    })
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del registro a eliminar", required = true, example = "1")
            @PathVariable Long id) {
        try {
            entradaVehiculoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
