package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.time.DayOfWeek;
import java.time.LocalTime;

//Horario de consulta
public class HorarioConsulta {

    private final DayOfWeek dia;
    private final LocalTime horaInicio;
    private final LocalTime horaFin;

    //Constructor
    public HorarioConsulta( DayOfWeek dia, LocalTime horaInicio, LocalTime horaFin ) {

        this.dia = dia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;

    }

    //Imprimir horario
    @Override
    public String toString() {

        return dia + " " + horaInicio + " - " + horaFin;

    }
}