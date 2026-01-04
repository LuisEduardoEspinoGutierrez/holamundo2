
package com.upiiz.holamundo.entities;

/**
 * Entidad simple de Paciente.
 * NOTA: No usamos JPA en este proyecto para mantenerlo simple,
 * almacenamos los datos en memoria a través de un servicio.
 */
public class Paciente {
    private Long id;
    private String nombre;
    private String diagnostico;

    public Paciente() {}

    public Paciente(Long id, String nombre, String diagnostico) {
        this.id = id;
        this.nombre = nombre;
        this.diagnostico = diagnostico;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }
}
