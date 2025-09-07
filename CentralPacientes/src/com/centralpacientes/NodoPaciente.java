package com.centralpacientes;


class NodoPaciente {
    Paciente dato;
    NodoPaciente siguiente;

    NodoPaciente(Paciente dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
