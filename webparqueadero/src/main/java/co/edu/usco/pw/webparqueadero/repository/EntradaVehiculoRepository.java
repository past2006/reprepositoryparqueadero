package co.edu.usco.pw.webparqueadero.repository;

import co.edu.usco.pw.webparqueadero.model.EntradaVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EntradaVehiculoRepository extends JpaRepository<EntradaVehiculo, Long> {
    List<EntradaVehiculo> findByActivoTrue();
    List<EntradaVehiculo> findByPlacaContainingIgnoreCase(String placa);
}
