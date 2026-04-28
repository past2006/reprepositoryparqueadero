package co.edu.usco.pw.webparqueadero.service;

import co.edu.usco.pw.webparqueadero.model.EntradaVehiculo;
import co.edu.usco.pw.webparqueadero.repository.EntradaVehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EntradaVehiculoService {

    @Autowired
    private EntradaVehiculoRepository entradaVehiculoRepository;

    public List<EntradaVehiculo> listarTodas() {
        return entradaVehiculoRepository.findAll();
    }

    public List<EntradaVehiculo> listarActivas() {
        return entradaVehiculoRepository.findByActivoTrue();
    }

    public Optional<EntradaVehiculo> buscarPorId(Long id) {
        return entradaVehiculoRepository.findById(id);
    }

    public EntradaVehiculo crear(EntradaVehiculo entrada) {
        if (entrada.getHoraEntrada() == null) {
            entrada.setHoraEntrada(LocalDateTime.now());
        }
        entrada.setActivo(true);
        return entradaVehiculoRepository.save(entrada);
    }

    public EntradaVehiculo actualizar(Long id, EntradaVehiculo datosActualizados) {
        EntradaVehiculo existente = entradaVehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrada no encontrada con ID: " + id));

        existente.setPlaca(datosActualizados.getPlaca());
        existente.setHoraEntrada(datosActualizados.getHoraEntrada());
        existente.setHoraSalida(datosActualizados.getHoraSalida());
        existente.setUbicacion(datosActualizados.getUbicacion());
        existente.setTipoVehiculo(datosActualizados.getTipoVehiculo());

        if (datosActualizados.getHoraSalida() != null) {
            existente.setActivo(false);
        }

        return entradaVehiculoRepository.save(existente);
    }

    /** Solo actualiza la ubicación (permiso ACOMODADOR) */
    public EntradaVehiculo actualizarUbicacion(Long id, String nuevaUbicacion) {
        EntradaVehiculo existente = entradaVehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrada no encontrada con ID: " + id));
        existente.setUbicacion(nuevaUbicacion);
        return entradaVehiculoRepository.save(existente);
    }

    /** Registra la salida del vehículo */
    public EntradaVehiculo registrarSalida(Long id) {
        EntradaVehiculo existente = entradaVehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrada no encontrada con ID: " + id));
        existente.setHoraSalida(LocalDateTime.now());
        existente.setActivo(false);
        return entradaVehiculoRepository.save(existente);
    }

    public void eliminar(Long id) {
        if (!entradaVehiculoRepository.existsById(id)) {
            throw new RuntimeException("Entrada no encontrada con ID: " + id);
        }
        entradaVehiculoRepository.deleteById(id);
    }
}
