package com.holding.holding_management_system.controller;

import com.holding.holding_management_system.dto.EmpresaDTO;
import com.holding.holding_management_system.service.EmpresaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final EmpresaService empresaService;
    private final com.holding.holding_management_system.service.PaisService paisService;
    private final com.holding.holding_management_system.service.VendedorService vendedorService;
    private final com.holding.holding_management_system.service.AsesorService asesorService;
    private final com.holding.holding_management_system.service.AreaService areaService;

    public AdminController(EmpresaService empresaService,
            com.holding.holding_management_system.service.PaisService paisService,
            com.holding.holding_management_system.service.VendedorService vendedorService,
            com.holding.holding_management_system.service.AsesorService asesorService,
            com.holding.holding_management_system.service.AreaService areaService) {
        this.empresaService = empresaService;
        this.paisService = paisService;
        this.vendedorService = vendedorService;
        this.asesorService = asesorService;
        this.areaService = areaService;
    }

    // --- Empresas ---

    @GetMapping("/empresas")
    public String listEmpresas(Model model) {
        model.addAttribute("empresas", empresaService.obtenerTodas());
        return "admin/empresa-list";
    }

    @GetMapping("/empresa/new")
    public String createEmpresaForm(Model model) {
        model.addAttribute("empresa", new EmpresaDTO());
        model.addAttribute("paises", paisService.obtenerTodos());
        return "admin/empresa-form";
    }

    @PostMapping("/empresa/save")
    public String saveEmpresa(@ModelAttribute("empresa") EmpresaDTO empresaDTO) {
        empresaService.guardar(empresaDTO);
        return "redirect:/admin/empresas";
    }

    @GetMapping("/empresa/delete/{id}")
    public String deleteEmpresa(@PathVariable Long id) {
        empresaService.eliminarEmpresa(id);
        return "redirect:/admin/empresas";
    }

    // --- Vendedores ---

    @GetMapping("/vendedores")
    public String listVendedores(Model model) {
        model.addAttribute("vendedores", vendedorService.obtenerTodos());
        return "admin/vendedor-list";
    }

    @GetMapping("/vendedor/new")
    public String createVendedorForm(Model model) {
        model.addAttribute("vendedor", new com.holding.holding_management_system.dto.VendedorDTO());
        model.addAttribute("empresas", empresaService.obtenerTodas());
        model.addAttribute("captadores", vendedorService.obtenerTodos()); // List of potential captadores
        return "admin/vendedor-form";
    }

    @PostMapping("/vendedor/save")
    public String saveVendedor(
            @ModelAttribute("vendedor") com.holding.holding_management_system.dto.VendedorDTO vendedorDTO) {
        vendedorService.guardar(vendedorDTO);
        return "redirect:/admin/vendedores";
    }

    @GetMapping("/vendedor/delete/{id}")
    public String deleteVendedor(@PathVariable Long id) {
        vendedorService.eliminarVendedor(id);
        return "redirect:/admin/vendedores";
    }

    // --- Asesores ---

    @GetMapping("/asesores")
    public String listAsesores(Model model) {
        model.addAttribute("asesores", asesorService.obtenerTodos());
        return "admin/asesor-list";
    }

    @GetMapping("/asesor/new")
    public String createAsesorForm(Model model) {
        model.addAttribute("asesor", new com.holding.holding_management_system.dto.AsesorDTO());
        model.addAttribute("empresas", empresaService.obtenerTodas());
        model.addAttribute("areas", areaService.obtenerTodas());
        return "admin/asesor-form";
    }

    @PostMapping("/asesor/save")
    public String saveAsesor(@ModelAttribute("asesor") com.holding.holding_management_system.dto.AsesorDTO asesorDTO) {
        asesorService.guardar(asesorDTO);
        return "redirect:/admin/asesores";
    }

    @GetMapping("/asesor/delete/{id}")
    public String deleteAsesor(@PathVariable Long id) {
        asesorService.eliminar(id);
        return "redirect:/admin/asesores";
    }
}
