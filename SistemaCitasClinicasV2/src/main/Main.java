package com.consultorio.main;

import com.consultorio.model.Paciente;
import com.consultorio.service.CitaService;
import com.consultorio.util.FileManager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        FileManager.inicializarArchivos();

        Scanner scanner = new Scanner(System.in);
        CitaService citaService = new CitaService();
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE CITAS CLÍNICAS ===");
            System.out.println("1. Agregar paciente");
            System.out.println("2. Mostrar pacientes");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre del paciente: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Edad: ");
                    int edad = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Motivo de consulta: ");
                    String motivo = scanner.nextLine();

                    Paciente paciente = new Paciente(nombre, edad, motivo);
                    citaService.agregarPaciente(paciente);
                    break;

                case 2:
                    citaService.mostrarPacientes();
                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 3);

        scanner.close();
    }
}