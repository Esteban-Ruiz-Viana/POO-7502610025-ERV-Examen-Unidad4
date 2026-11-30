package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.time.LocalDate;

//Vacaciones
public class PeriodoVacaciones {

    private final LocalDate fechaInicio;
    private final LocalDate fechaFin;
    private boolean disfrutadas; //false = planificadas

    //Constructor
    public PeriodoVacaciones( LocalDate fechaInicio, LocalDate fechaFin, boolean disfrutadas ) {

        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.disfrutadas = disfrutadas;

    }

    //Marcar disfrutadas
    public void marcarDisfrutadas() {

        disfrutadas = true;

    }

    //Imprimir periodo
    @Override
    public String toString() {

        if ( disfrutadas ) {

            return fechaInicio + " a " + fechaFin + " [DISFRUTADAS]";

        }

        return fechaInicio + " a " + fechaFin + " [PLANIFICADAS]";

    }
}