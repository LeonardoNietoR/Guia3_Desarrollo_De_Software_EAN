package com.centralpacientes;


public class Paciente {
    private String id;       
    private String nombre;
    private int    edad;
    private String clinica;  

    public Paciente(String id, String nombre, int edad, String clinica) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id no puede ser vacío");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("nombre no puede ser vacío");
        if (edad < 0) throw new IllegalArgumentException("edad inválida");
        if (clinica == null || clinica.isBlank()) throw new IllegalArgumentException("clínica no puede ser vacía");

        this.id = id.trim();
        this.nombre = nombre.trim();
        this.edad = edad;
        this.clinica = clinica.trim();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getClinica() { return clinica; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("nombre no puede ser vacío");
        this.nombre = nombre.trim();
    }

    public void setEdad(int edad) {
        if (edad < 0) throw new IllegalArgumentException("edad inválida");
        this.edad = edad;
    }

    public void setClinica(String clinica) {
        if (clinica == null || clinica.isBlank()) throw new IllegalArgumentException("clínica no puede ser vacía");
        this.clinica = clinica.trim();
    }

    @Override
    public String toString() {
        return String.format("Paciente{id='%s', nombre='%s', edad=%d, clinica='%s'}",
                id, nombre, edad, clinica);
    }
}
