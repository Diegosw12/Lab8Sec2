package Controlador;

import Modulo.Funcionario;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class GestorAsistencia {

    private static final DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd_MM_yyyy");

    private static final DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");


    private static final LocalTime horaLimiteEntrada = LocalTime.of(8, 30);
    private static final LocalTime horaLimiteSalida = LocalTime.of(17, 30);

    public void registrarIngreso(Funcionario funcionario, LocalTime horaIngreso) {
        LocalDate hoy = LocalDate.now();
        String nombreArchivo = "Ingreso Funcionarios Fecha_" + hoy.format(formatoFecha) + ".txt";

        String etiquetaAtraso = "";
        if (horaIngreso.isAfter(horaLimiteEntrada)) {
            etiquetaAtraso = "ATRASO";
        }

        String registro = String.format("Rut: [%s] | Nombre: [%s] | Hora de ingreso: [%s] [%s]",
                funcionario.getRut(), funcionario.getNombre(), horaIngreso.format(formatoHora), etiquetaAtraso);

        escribirEnArchivo(nombreArchivo, registro);
    }

    public void registrarSalida(Funcionario funcionario, LocalTime horaSalida) {
        LocalDate hoy = LocalDate.now();
        String nombreArchivo = "Salida Funcionarios Fecha_" + hoy.format(formatoFecha) + ".txt";

        String etiquetaExtra = "";

        //Ayuda con IA en este if
        if (horaSalida.isAfter(horaLimiteSalida)) {
            Duration diferencia = Duration.between(horaLimiteSalida, horaSalida);
            long horas = diferencia.toHours();
            long minutos = diferencia.toMinutes() % 60;
            etiquetaExtra = String.format(" (TIEMPO EXTRA: %dh %dm)", horas, minutos);
        }

        String registro = String.format("Rut: [%s] | Nombre: [%s] | Hora de salida: [%s] [%s]",
                funcionario.getRut(), funcionario.getNombre(), horaSalida.format(formatoHora), etiquetaExtra);

        escribirEnArchivo(nombreArchivo, registro);
    }

    private void escribirEnArchivo(String nombreArchivo, String linea) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo, true))) {
            writer.write(linea);
            writer.newLine();
            System.out.println("Registro guardado con éxito en: " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al intentar escribir en el archivo: " + e.getMessage());
        }
    }
}