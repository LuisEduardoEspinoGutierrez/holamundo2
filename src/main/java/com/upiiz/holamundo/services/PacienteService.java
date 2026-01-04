
package com.upiiz.holamundo.services;

import com.upiiz.holamundo.entities.Paciente;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Servicio en memoria con datos de ejemplo + paginación manual.
 * pageIndex es 1-based para que sea más amigable en las URLs (?page=1).
 */
@Service
public class PacienteService {
    private final List<Paciente> pacientes = new ArrayList<>();
    private long nextId = 1L;
    private final int PAGE_SIZE = 8; // como en la maqueta

    public PacienteService() {
        // Datos semilla como en la imagen
        crear(new Paciente(null, "Juan Pérez", "Hipertensión arterial"));
        crear(new Paciente(null, "María López", "Diabetes tipo 2"));
        crear(new Paciente(null, "Carlos Hernández", "Asma"));
        crear(new Paciente(null, "Ana Martínez", "Gripe común"));
        crear(new Paciente(null, "Luis Rodríguez", "Gastritis"));
        crear(new Paciente(null, "Sofía Ramírez", "Migraña"));
        crear(new Paciente(null, "Pedro González", "Fractura de tibia"));
        crear(new Paciente(null, "Laura Fernández", "Alergia estacional"));
        // Agregamos unos extra para que se vea la paginación
        crear(new Paciente(null, "Gabriela Ortiz", "Hipotiroidismo"));
        crear(new Paciente(null, "Jorge Salas", "Covid-19"));
        crear(new Paciente(null, "Diego Cruz", "Otitis"));
        crear(new Paciente(null, "Paola Suárez", "Artritis"));
    }

    public int getPageSize() { return PAGE_SIZE; }

    public List<Paciente> listarPagina(int pageIndex) {
        if (pageIndex < 1) pageIndex = 1;
        int from = (pageIndex - 1) * PAGE_SIZE;
        int to = Math.min(from + PAGE_SIZE, pacientes.size());
        if (from >= pacientes.size()) return new ArrayList<>();
        return pacientes.subList(from, to);
    }

    public int totalPaginas() {
        return (int)Math.ceil((double) pacientes.size() / PAGE_SIZE);
    }

    public List<Paciente> listarTodos() {
        return pacientes.stream()
                .sorted(Comparator.comparingLong(p -> p.getId()))
                .toList();
    }

    public Paciente crear(Paciente p) {
        p.setId(nextId++);
        pacientes.add(p);
        return p;
    }

    public Optional<Paciente> buscarPorId(Long id) {
        return pacientes.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public boolean actualizar(Long id, String nombre, String diagnostico) {
        Optional<Paciente> opt = buscarPorId(id);
        if (opt.isEmpty()) return false;
        Paciente p = opt.get();
        p.setNombre(nombre);
        p.setDiagnostico(diagnostico);
        return true;
    }

    public boolean eliminar(Long id) {
        return pacientes.removeIf(p -> p.getId().equals(id));
    }
}
