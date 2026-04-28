package co.edu.usco.pw.webparqueadero.controller;

import co.edu.usco.pw.webparqueadero.model.*;
import co.edu.usco.pw.webparqueadero.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

@Controller
public class MainController {

    @Autowired
    private EntradaVehiculoService entradaVehiculoService;

    @Autowired
    private TipoVehiculoService tipoVehiculoService;

    @Autowired
    private UsuarioService usuarioService;

    // ===== LOGIN =====
    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    // ===== DASHBOARD (redirige según rol) =====
    @GetMapping("/dashboard")
    public String dashboard(Authentication auth) {
        for (GrantedAuthority authority : auth.getAuthorities()) {
            String role = authority.getAuthority();
            if (role.equals("ROLE_ADMINISTRADOR")) return "redirect:/admin/entradas";
            if (role.equals("ROLE_ACOMODADOR"))    return "redirect:/acomodador/entradas";
            if (role.equals("ROLE_CLIENTE"))       return "redirect:/cliente/entradas";
        }
        return "redirect:/login";
    }

    // ===== ACCESO DENEGADO =====
    @GetMapping("/acceso-denegado")
    public String accesoDenegado() {
        return "error/acceso-denegado";
    }

    // =====================================================================
    // ADMINISTRADOR - ENTRADAS
    // =====================================================================
    @GetMapping("/admin/entradas")
    public String adminEntradas(Model model) {
        model.addAttribute("entradas", entradaVehiculoService.listarTodas());
        model.addAttribute("rol", "ADMINISTRADOR");
        return "admin/entradas-lista";
    }

    @GetMapping("/admin/entradas/nueva")
    public String nuevaEntradaForm(Model model) {
        model.addAttribute("entrada", new EntradaVehiculo());
        model.addAttribute("tipos", tipoVehiculoService.listarTodos());
        model.addAttribute("ahora", LocalDateTime.now());
        return "admin/entrada-form";
    }

    @PostMapping("/admin/entradas/nueva")
    public String guardarEntrada(@Valid @ModelAttribute("entrada") EntradaVehiculo entrada,
                                  BindingResult result, Model model,
                                  RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("tipos", tipoVehiculoService.listarTodos());
            return "admin/entrada-form";
        }
        entradaVehiculoService.crear(entrada);
        redirectAttrs.addFlashAttribute("mensaje", "Entrada registrada exitosamente");
        return "redirect:/admin/entradas";
    }

    @GetMapping("/admin/entradas/editar/{id}")
    public String editarEntradaForm(@PathVariable Long id, Model model) {
        EntradaVehiculo entrada = entradaVehiculoService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Entrada no encontrada"));
        model.addAttribute("entrada", entrada);
        model.addAttribute("tipos", tipoVehiculoService.listarTodos());
        return "admin/entrada-editar";
    }

    @PostMapping("/admin/entradas/editar/{id}")
    public String actualizarEntrada(@PathVariable Long id,
                                     @Valid @ModelAttribute("entrada") EntradaVehiculo entrada,
                                     BindingResult result, Model model,
                                     RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("tipos", tipoVehiculoService.listarTodos());
            return "admin/entrada-editar";
        }
        entradaVehiculoService.actualizar(id, entrada);
        redirectAttrs.addFlashAttribute("mensaje", "Entrada actualizada exitosamente");
        return "redirect:/admin/entradas";
    }

    @GetMapping("/admin/entradas/salida/{id}")
    public String registrarSalida(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        entradaVehiculoService.registrarSalida(id);
        redirectAttrs.addFlashAttribute("mensaje", "Salida registrada exitosamente");
        return "redirect:/admin/entradas";
    }

    @GetMapping("/admin/entradas/eliminar/{id}")
    public String eliminarEntrada(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        entradaVehiculoService.eliminar(id);
        redirectAttrs.addFlashAttribute("mensaje", "Registro eliminado exitosamente");
        return "redirect:/admin/entradas";
    }

    // =====================================================================
    // ACOMODADOR - ENTRADAS
    // =====================================================================
    @GetMapping("/acomodador/entradas")
    public String acomodadorEntradas(Model model) {
        model.addAttribute("entradas", entradaVehiculoService.listarTodas());
        model.addAttribute("rol", "ACOMODADOR");
        return "acomodador/entradas-lista";
    }

    @GetMapping("/acomodador/entradas/ubicacion/{id}")
    public String editarUbicacionForm(@PathVariable Long id, Model model) {
        EntradaVehiculo entrada = entradaVehiculoService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Entrada no encontrada"));
        model.addAttribute("entrada", entrada);
        return "acomodador/ubicacion-form";
    }

    @PostMapping("/acomodador/entradas/ubicacion/{id}")
    public String actualizarUbicacion(@PathVariable Long id,
                                       @RequestParam String ubicacion,
                                       RedirectAttributes redirectAttrs) {
        entradaVehiculoService.actualizarUbicacion(id, ubicacion);
        redirectAttrs.addFlashAttribute("mensaje", "Ubicación actualizada exitosamente");
        return "redirect:/acomodador/entradas";
    }

    // =====================================================================
    // CLIENTE - ENTRADAS (solo visualización)
    // =====================================================================
    @GetMapping("/cliente/entradas")
    public String clienteEntradas(Model model) {
        model.addAttribute("entradas", entradaVehiculoService.listarTodas());
        model.addAttribute("rol", "CLIENTE");
        return "cliente/entradas-lista";
    }
}
