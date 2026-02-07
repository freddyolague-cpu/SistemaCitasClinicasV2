package com.consultorio.util;

import java.io.File;
import java.io.IOException;

public class FileManager {

    private static final String DB_FOLDER = "db";
    private static final String PACIENTES_FILE = "db/pacientes.txt";

    public static void inicializarArchivos() {

        File carpeta = new File(DB_FOLDER);

        if (!carpeta.exists()) {
            carpeta.mkdir();
            System.out.println("Carpeta db creada automáticamente.");
        }

        File archivoPacientes = new File(PACIENTES_FILE);

        if (!archivoPacientes.exists()) {
            try {
                archivoPacientes.createNewFile();
                System.out.println("Archivo pacientes.txt creado automáticamente.");
            } catch (IOException e) {
                System.out.println("Error al crear archivo de pacientes.");
            }
        }
    }

    public static String getPacientesFile() {
        return PACIENTES_FILE;
    }
}
