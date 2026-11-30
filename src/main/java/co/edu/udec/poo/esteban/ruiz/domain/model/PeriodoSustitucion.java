package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.time.LocalDate;

//Alta y baja
public class PeriodoSustitucion {

    private final LocalDate fechaAlta;
    private LocalDate fechaBaja;

    //Constructor
    public PeriodoSustitucion( LocalDate fechaAlta ) {

        this.fechaAlta = fechaAlta;

    }

    public LocalDate getFechaAlta() {

        return fechaAlta;

    }

    public LocalDate getFechaBaja() {

        return fechaBaja;

    }

    //Registrar baja
    public void setFechaBaja( LocalDate fechaBaja ) {

        this.fechaBaja = fechaBaja;

    }

    //Imprimir período
    @Override
    public String toString() {

        //Null es que no hubo baja
        if ( fechaBaja == null ) {

            return "Alta " + fechaAlta + " / Sin baja";

        }

        return "Alta " + fechaAlta + " / Baja " + fechaBaja;

    }
}