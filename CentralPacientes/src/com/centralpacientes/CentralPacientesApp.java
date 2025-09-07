package com.centralpacientes;

import java.util.Scanner;


public class CentralPacientesApp {

    private final ListaPacientes lista = new ListaPacientes();
    private final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new CentralPacientesApp().ejecutar();
    }

    private void ejecutar() {
        boolean salir = false;
        while (!salir) {
            imprimirMenu();
            String opcion = sc.nextLine().trim();
            switch (opcion) {
                case "1": registrar(); break;
                case "2": buscar(); break;
                case "3": actualizar(); break;
                case "4": eliminar(); break;
                case "5": listar(); break;
                case "0": salir = true; break;
                default: System.out.println("Opción inválida");
            }
            System.out.println();
        }
        System.out.println("Hasta pronto.");
    }

    private void imprimirMenu() {
        System.out.println("=== Central de Pacientes ===");
        System.out.println("1. Registrar paciente");
        System.out.println("2. Buscar por ID");
        System.out.println("3. Actualizar datos");
        System.out.println("4. Eliminar por ID");
        System.out.println("5. Listar todos");
        System.out.println("0. Salir");
        System.out.print("Seleccione: ");
    }

    private void registrar() {
        try {
            System.out.print("ID: ");
            String id = sc.nextLine();
            if (lista.buscarPorId(id) != null) {
                System.out.println("Ya existe un paciente con ese ID.");
                return;
            }
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Edad: ");
            int edad = Integer.parseInt(sc.nextLine());
            System.out.print("Clínica: ");
            String clinica = sc.nextLine();
            lista.insertar(new Paciente(id, nombre, edad, clinica));
            System.out.println("Paciente registrado.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void buscar() {
        System.out.print("ID a buscar: ");
        String id = sc.nextLine();
        Paciente p = lista.buscarPorId(id);
        if (p == null) System.out.println("No encontrado.");
        else System.out.println(p);
    }

    private void actualizar() {
        System.out.print("ID a actualizar: ");
        String id = sc.nextLine();
        Paciente p = lista.buscarPorId(id);
        if (p == null) {
            System.out.println("No encontrado.");
            return;
        }
        System.out.print("Nuevo nombre (enter para mantener): ");
        String nombre = sc.nextLine();
        if (nombre.isBlank()) nombre = null;

        System.out.print("Nueva edad (enter para mantener): ");
        String sEdad = sc.nextLine();
        Integer edad = sEdad.isBlank() ? null : Integer.parseInt(sEdad);

        System.out.print("Nueva clínica (enter para mantener): ");
        String clinica = sc.nextLine();
        if (clinica.isBlank()) clinica = null;

        boolean ok = lista.actualizar(id, nombre, edad, clinica);
        System.out.println(ok ? "Actualizado." : "No se pudo actualizar.");
    }

    private void eliminar() {
        System.out.print("ID a eliminar: ");
        String id = sc.nextLine();
        boolean ok = lista.eliminarPorId(id);
        System.out.println(ok ? "Eliminado." : "No encontrado.");
    }

    private void listar() {
        if (lista.estaVacia()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }
        System.out.println("Total: " + lista.tamanio());
        lista.paraCada(System.out::println);
    }
}
