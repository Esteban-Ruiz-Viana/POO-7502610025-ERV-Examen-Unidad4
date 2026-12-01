package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.time.LocalDate;

//Medicamento dentro de una receta
public class DetalleReceta {

    private final Medicamento medicamento;
    private final int cantidad;
    private final String dosis;
    private final LocalDate fechaInicio;
    private final LocalDate fechaFin;

    //Constructor
    public DetalleReceta( Medicamento medicamento, int cantidad, String dosis,
                          LocalDate fechaInicio, LocalDate fechaFin ) {

        this.medicamento = medicamento;
        this.cantidad = cantidad;
        this.dosis = dosis;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;

    }

    public Medicamento getMedicamento() {

        return medicamento;

    }

    //Imprimir detalle
    @Override
    public String toString() {

        return "Medicamento: " + medicamento.getNombreComercial()
                + "\nCantidad: " + cantidad
                + "\nDosis: " + dosis
                + "\nTratamiento: " + fechaInicio + " a " + fechaFin;

    }
}
