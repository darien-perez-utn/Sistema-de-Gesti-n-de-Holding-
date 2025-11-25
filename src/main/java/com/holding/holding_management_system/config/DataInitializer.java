package com.holding.holding_management_system.config;

import com.holding.holding_management_system.model.*;
import com.holding.holding_management_system.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.Arrays;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(
            UsuarioRepository usuarioRepository,
            PaisRepository paisRepository,
            AreaRepository areaRepository,
            EmpresaRepository empresaRepository,
            VendedorRepository vendedorRepository,
            AsesorRepository asesorRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {
            // ========================================
            // 1. USUARIOS
            // ========================================
            if (usuarioRepository.count() == 0) {
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin"));
                admin.setRol(Usuario.Rol.ADMIN);
                usuarioRepository.save(admin);

                Usuario vendedor = new Usuario();
                vendedor.setUsername("vendedor");
                vendedor.setPassword(passwordEncoder.encode("vendedor"));
                vendedor.setRol(Usuario.Rol.VENDEDOR);
                usuarioRepository.save(vendedor);

                Usuario asesor = new Usuario();
                asesor.setUsername("asesor");
                asesor.setPassword(passwordEncoder.encode("asesor"));
                asesor.setRol(Usuario.Rol.ASESOR);
                usuarioRepository.save(asesor);

                System.out.println("✅ Usuarios iniciales creados");
            }

            // ========================================
            // 2. PAÍSES
            // ========================================
            if (paisRepository.count() == 0) {
                Pais argentina = new Pais();
                argentina.setNombre("Argentina");
                argentina.setCapital("Buenos Aires");
                argentina.setNumeroHabitantes(45000000L);
                argentina.setPib(487000000000.0);
                paisRepository.save(argentina);

                Pais brasil = new Pais();
                brasil.setNombre("Brasil");
                brasil.setCapital("Brasilia");
                brasil.setNumeroHabitantes(215000000L);
                brasil.setPib(1920000000000.0);
                paisRepository.save(brasil);

                Pais chile = new Pais();
                chile.setNombre("Chile");
                chile.setCapital("Santiago");
                chile.setNumeroHabitantes(19000000L);
                chile.setPib(317000000000.0);
                paisRepository.save(chile);

                System.out.println("✅ Países creados");
            }

            // ========================================
            // 3. ÁREAS
            // ========================================
            if (areaRepository.count() == 0) {
                Area tecnologia = new Area();
                tecnologia.setNombre("Tecnología");
                tecnologia.setDescripcion("Desarrollo y soporte técnico");
                areaRepository.save(tecnologia);

                Area marketing = new Area();
                marketing.setNombre("Marketing");
                marketing.setDescripcion("Estrategias de mercado");
                areaRepository.save(marketing);

                Area ventas = new Area();
                ventas.setNombre("Ventas");
                ventas.setDescripcion("Gestión comercial");
                areaRepository.save(ventas);

                System.out.println("✅ Áreas creadas");
            }

            // ========================================
            // 4. EMPRESAS
            // ========================================
            if (empresaRepository.count() == 0) {
                Pais argentina = paisRepository.findAll().get(0);

                Empresa empresa1 = new Empresa();
                empresa1.setNombre("CableVisión Argentina");
                empresa1.setFacturacionAnual(5000000.0);
                empresa1.setFechaEntrada(LocalDate.of(2020, 1, 15));
                empresa1.setNumeroVendedores(10);
                empresa1.setSede(argentina);
                empresaRepository.save(empresa1);

                System.out.println("✅ Empresas creadas");
            }

            System.out.println("✅ Inicialización de datos completada");
        };
    }
}
