package com.consultorio.service;

import com.consultorio.model.Paciente;
import com.consultorio.util.FileManager;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CitaService {

    private List<Paciente> pacientes;

    public CitaService() {
        pacientes = new ArrayList<>();
        cargarPacientesDesdeArchivo();
    }

    public void agregarPaciente(Paciente paciente) {
        pacientes.add(paciente);
        guardarPacienteEnArchivo(paciente);
        System.out.println("Paciente agregado correctamente.");
    }

    public void mostrarPacientes() {
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
        } else {
            System.out.println("=== Lista de Pacientes ===");
            for (Paciente p : pacientes) {
                System.out.println(p);
            }
        }
    }

    private void guardarPacienteEnArchivo(Paciente paciente) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FileManager.getPacientesFile(), true))) {

            writer.write(paciente.toFileFormat());
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error al guardar paciente en archivo.");
        }
    }

    private void cargarPacientesDesdeArchivo() {
        try (BufferedReader reader = new BufferedReader(
                new FileReader(FileManager.getPacientesFile()))) {

            String linea;

            while ((linea = reader.readLine()) != null) {

                String[] datos = linea.split(",");

                if (datos.length == 3) {
                    String nombre = datos[0];
                    int edad = Integer.parseInt(datos[1]);
                    String motivo = datos[2];

                    pacientes.add(new Paciente(nombre, edad, motivo));
                }
            }

        } catch (IOException e) {
            System.out.println("Error al cargar pacientes.");
        }
    }
}