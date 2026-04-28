package co.edu.usco.pw.webparqueadero.config;

import co.edu.usco.pw.webparqueadero.model.*;
import co.edu.usco.pw.webparqueadero.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TipoVehiculoRepository tipoVehiculoRepository;

    @Autowired
    private EntradaVehiculoRepository entradaVehiculoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Crear tipos de vehículo si no existen
        if (tipoVehiculoRepository.count() == 0) {
            tipoVehiculoRepository.save(new TipoVehiculo(null, "Automóvil", "Vehículo de 4 ruedas para uso personal"));
            tipoVehiculoRepository.save(new TipoVehiculo(null, "Motocicleta", "Vehículo de 2 ruedas"));
            tipoVehiculoRepository.save(new TipoVehiculo(null, "Camioneta", "Vehículo SUV o pickup"));
            tipoVehiculoRepository.save(new TipoVehiculo(null, "Bus", "Vehículo de transporte público"));
            tipoVehiculoRepository.save(new TipoVehiculo(null, "Camión", "Vehículo de carga pesada"));
            tipoVehiculoRepository.save(new TipoVehiculo(null, "Bicicleta", "Vehículo no motorizado de 2 ruedas"));
        }

        // Crear usuarios por defecto si no existen
        if (usuarioRepository.count() == 0) {
            usuarioRepository.save(new Usuario(null, "Administrador Principal", "admin",
                    "admin@parqueadero.com", passwordEncoder.encode("admin123"), Usuario.Rol.ADMINISTRADOR));

            usuarioRepository.save(new Usuario(null, "Carlos Acomodador", "acomodador1",
                    "acomodador@parqueadero.com", passwordEncoder.encode("acomo123"), Usuario.Rol.ACOMODADOR));

            usuarioRepository.save(new Usuario(null, "María Cliente", "cliente1",
                    "cliente@parqueadero.com", passwordEncoder.encode("cliente123"), Usuario.Rol.CLIENTE));
        }

        // Crear algunas entradas de ejemplo si no existen
        if (entradaVehiculoRepository.count() == 0) {
            TipoVehiculo auto = tipoVehiculoRepository.findAll().get(0);
            TipoVehiculo moto = tipoVehiculoRepository.findAll().get(1);

            entradaVehiculoRepository.save(new EntradaVehiculo(null, "ABC123",
                    LocalDateTime.now().minusHours(3), null, "A-1", auto, true));

            entradaVehiculoRepository.save(new EntradaVehiculo(null, "XYZ456",
                    LocalDateTime.now().minusHours(5), LocalDateTime.now().minusHours(1), "B-12", moto, false));

            entradaVehiculoRepository.save(new EntradaVehiculo(null, "DEF789",
                    LocalDateTime.now().minusHours(1), null, "CS-3", auto, true));
        }
    }
}
