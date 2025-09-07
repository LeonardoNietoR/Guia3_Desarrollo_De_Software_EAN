package com.centralpacientes;

import java.util.NoSuchElementException;
import java.util.function.Predicate;


public class ListaPacientes {
    private NodoPaciente cabeza;
    private int tam;

    public ListaPacientes() {
        this.cabeza = null;
        this.tam = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int tamanio() {
        return tam;
    }

  
    public void insertar(Paciente p) {
        if (p == null) throw new IllegalArgumentException("paciente null");
        NodoPaciente nuevo = new NodoPaciente(p);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoPaciente actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tam++;
    }


    public void insertarAlInicio(Paciente p) {
        if (p == null) throw new IllegalArgumentException("paciente null");
        NodoPaciente nuevo = new NodoPaciente(p);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tam++;
    }

    
    public Paciente buscarPorId(String id) {
        NodoPaciente actual = cabeza;
        while (actual != null) {
            if (actual.dato.getId().equals(id)) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    
    public boolean actualizar(String id, String nuevoNombre, Integer nuevaEdad, String nuevaClinica) {
        Paciente p = buscarPorId(id);
        if (p == null) return false;
        if (nuevoNombre != null) p.setNombre(nuevoNombre);
        if (nuevaEdad != null) p.setEdad(nuevaEdad);
        if (nuevaClinica != null) p.setClinica(nuevaClinica);
        return true;
    }

  
    public boolean eliminarPorId(String id) {
        if (cabeza == null) return false;
        if (cabeza.dato.getId().equals(id)) {
            cabeza = cabeza.siguiente;
            tam--;
            return true;
        }
        NodoPaciente actual = cabeza;
        while (actual.siguiente != null && !actual.siguiente.dato.getId().equals(id)) {
            actual = actual.siguiente;
        }
        if (actual.siguiente == null) return false;
        actual.siguiente = actual.siguiente.siguiente;
        tam--;
        return true;
    }


    public void paraCada(java.util.function.Consumer<Paciente> accion) {
        NodoPaciente actual = cabeza;
        while (actual != null) {
            accion.accept(actual.dato);
            actual = actual.siguiente;
        }
    }


    public Paciente primeroQueCumpla(Predicate<Paciente> predicado) {
        NodoPaciente actual = cabeza;
        while (actual != null) {
            if (predicado.test(actual.dato)) return actual.dato;
            actual = actual.siguiente;
        }
        return null;
    }

  
    public Paciente obtener(int indice) {
        if (indice < 0 || indice >= tam) throw new IndexOutOfBoundsException();
        NodoPaciente actual = cabeza;
        int i = 0;
        while (i < indice) {
            actual = actual.siguiente;
            i++;
        }
        return actual.dato;
    }
}
