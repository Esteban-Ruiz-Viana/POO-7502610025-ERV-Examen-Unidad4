package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

//Receta
public class Receta {

    private final String codigo;
    private final List<DetalleReceta> detalles = new ArrayList<>();

    //Constructor
    public Receta( String codigo ) {

        this.codigo = codigo;

    }

    //Agregar medicamento
    public void agregarDetalle( DetalleReceta detalle ) {

        detalles.add( detalle );

    }

    //Ver medicamentos
    public List<DetalleReceta> getDetalles() {

        return detalles;

    }

    //Imprimir receta
    @Override
    public String toString() {

        String texto = "RECETA " + codigo;

        for ( DetalleReceta detalle : detalles ) {

            texto = texto + "\n\n" + detalle;

        }

        return texto;

    }
}
