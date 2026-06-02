package Vista;

import Controlador.GestorAsistencia;
import Modulo.Funcionario;

import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        GestorAsistencia gestor = new GestorAsistencia();

        Funcionario fun = new Funcionario("11.111.111-1", "Dustin Poirier");

        System.out.println("Control de Asistencia");

        LocalTime horaLlegada = LocalTime.of(9, 15);
        gestor.registrarIngreso(fun, horaLlegada);

        LocalTime horaSalida = LocalTime.of(18, 15);
        gestor.registrarSalida(fun, horaSalida);
    }
}