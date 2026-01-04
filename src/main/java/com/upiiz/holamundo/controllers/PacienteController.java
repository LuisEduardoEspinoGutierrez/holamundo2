
package com.upiiz.holamundo.controllers;

import com.upiiz.holamundo.entities.Paciente;
import com.upiiz.holamundo.services.PacienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador MVC para CRUD de Pacientes.
 * Rutas principales:
 *  - GET /pacientes          => listado con paginación (?page=1)
 *  - GET /pacientes/nuevo    => formulario de creación
 *  - POST /pacientes         => guardar nuevo
 *  - GET /pacientes/editar/{id}  => formulario de edición
 *  - POST /pacientes/editar/{id} => actualizar
 *  - POST /pacientes/eliminar/{id} => eliminar (con confirmación previa)
 */
@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(@RequestParam(defaultValue = "1") int page, Model model) {
        model.addAttribute("pacientes", service.listarPagina(page));
        model.addAttribute("paginaActual", page);
        model.addAttribute("totalPaginas", service.totalPaginas());
        model.addAttribute("pageSize", service.getPageSize());
        return "pacientes/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "pacientes/form";
    }

    @PostMapping
    public String crear(@ModelAttribute Paciente paciente) {
        if (paciente.getDiagnostico() == null) paciente.setDiagnostico("");
        service.crear(paciente);
        return "redirect:/pacientes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Paciente p = service.buscarPorId(id).orElse(null);
        if (p == null) return "redirect:/pacientes";
        model.addAttribute("paciente", p);
        model.addAttribute("modoEdicion", true);
        return "pacientes/form";
    }

    @PostMapping("/editar/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute Paciente paciente) {
        service.actualizar(id, paciente.getNombre(), paciente.getDiagnostico());
        return "redirect:/pacientes";
    }

    @GetMapping("/eliminar/{id}")
    public String confirmarEliminar(@PathVariable Long id, Model model) {
        Paciente p = service.buscarPorId(id).orElse(null);
        if (p == null) return "redirect:/pacientes";
        model.addAttribute("paciente", p);
        return "pacientes/eliminar";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/pacientes";
    }
}
