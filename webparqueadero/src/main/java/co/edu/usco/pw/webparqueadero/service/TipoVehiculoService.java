package co.edu.usco.pw.webparqueadero.service;

import co.edu.usco.pw.webparqueadero.model.TipoVehiculo;
import co.edu.usco.pw.webparqueadero.repository.TipoVehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TipoVehiculoService {

    @Autowired
    private TipoVehiculoRepository tipoVehiculoRepository;

    public List<TipoVehiculo> listarTodos() {
        return tipoVehiculoRepository.findAll();
    }

    public Optional<TipoVehiculo> buscarPorId(Long id) {
        return tipoVehiculoRepository.findById(id);
    }

    public TipoVehiculo crear(TipoVehiculo tipoVehiculo) {
        return tipoVehiculoRepository.save(tipoVehiculo);
    }

    public TipoVehiculo actualizar(Long id, TipoVehiculo datos) {
        TipoVehiculo existente = tipoVehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de vehículo no encontrado con ID: " + id));
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        return tipoVehiculoRepository.save(existente);
    }

    public void eliminar(Long id) {
        tipoVehiculoRepository.deleteById(id);
    }
}
