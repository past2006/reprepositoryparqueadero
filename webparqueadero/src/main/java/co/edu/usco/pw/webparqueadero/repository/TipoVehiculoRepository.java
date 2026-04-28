package co.edu.usco.pw.webparqueadero.repository;

import co.edu.usco.pw.webparqueadero.model.TipoVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoVehiculoRepository extends JpaRepository<TipoVehiculo, Long> {
}
