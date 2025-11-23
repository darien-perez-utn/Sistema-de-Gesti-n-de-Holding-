package com.holding.holding_management_system.controller;

import com.holding.holding_management_system.dto.VendedorDTO;
import com.holding.holding_management_system.dto.AsesorDTO;
import com.holding.holding_management_system.model.Usuario;
import com.holding.holding_management_system.repository.UsuarioRepository;
import com.holding.holding_management_system.service.VendedorService;
import com.holding.holding_management_system.service.AsesorService;
import com.holding.holding_management_system.service.EmpresaService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    private final UsuarioRepository usuarioRepository;
    private final VendedorService vendedorService;
    private final AsesorService asesorService;
    private final EmpresaService empresaService;

    public ViewController(UsuarioRepository usuarioRepository,
            VendedorService vendedorService,
            AsesorService asesorService,
            EmpresaService empresaService) {
        this.usuarioRepository = usuarioRepository;
        this.vendedorService = vendedorService;
        this.asesorService = asesorService;
        this.empresaService = empresaService;
    }

    @GetMapping("/auth/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/home")
    public String home(Authentication authentication) {
        if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
            return "redirect:/admin/dashboard";
        } else if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_VENDEDOR"))) {
            return "redirect:/vendedor/dashboard";
        } else if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ASESOR"))) {
            return "redirect:/asesor/dashboard";
        }
        return "redirect:/auth/login";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin/dashboard";
    }

    @GetMapping("/vendedor/dashboard")
    public String vendedorDashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Find the vendedor by codigo (assuming username matches codigo)
        try {
            VendedorDTO vendedor = vendedorService.obtenerTodos().stream()
                    .filter(v -> v.getCodigo().equals(usuario.getUsername()))
                    .findFirst()
                    .orElse(null);

            if (vendedor != null) {
                model.addAttribute("vendedor", vendedor);
                model.addAttribute("captadosCount", vendedorService.obtenerVendedoresCaptados(vendedor.getId()).size());
                model.addAttribute("captados", vendedorService.obtenerVendedoresCaptados(vendedor.getId()));

                // Get empresa name
                if (vendedor.getEmpresaId() != null) {
                    String empresaNombre = empresaService.obtenerTodas().stream()
                            .filter(e -> e.getId().equals(vendedor.getEmpresaId()))
                            .map(e -> e.getNombre())
                            .findFirst()
                            .orElse("-");
                    model.addAttribute("empresaNombre", empresaNombre);
                }
            }
        } catch (Exception e) {
            // Handle case where vendedor is not found
            model.addAttribute("vendedor", null);
            model.addAttribute("captadosCount", 0);
        }

        return "vendedor/dashboard";
    }

    @GetMapping("/asesor/dashboard")
    public String asesorDashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Find the asesor by codigo (assuming username matches codigo)
        try {
            AsesorDTO asesor = asesorService.obtenerTodos().stream()
                    .filter(a -> a.getCodigo().equals(usuario.getUsername()))
                    .findFirst()
                    .orElse(null);

            if (asesor != null) {
                model.addAttribute("asesor", asesor);
                model.addAttribute("empresasCount", asesor.getEmpresas() != null ? asesor.getEmpresas().size() : 0);
                model.addAttribute("areasCount", asesor.getAreas() != null ? asesor.getAreas().size() : 0);
                model.addAttribute("asignacionesCount", 0); // TODO: Implement asignaciones count
            }
        } catch (Exception e) {
            // Handle case where asesor is not found
            model.addAttribute("asesor", null);
            model.addAttribute("empresasCount", 0);
            model.addAttribute("areasCount", 0);
            model.addAttribute("asignacionesCount", 0);
        }

        return "asesor/dashboard";
    }
}
