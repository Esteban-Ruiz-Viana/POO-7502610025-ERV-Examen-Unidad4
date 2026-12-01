package co.edu.udec.poo.esteban.ruiz.domain.model;

//Diagnostico
public class Diagnostico {

    private final String codigo;
    private final String descripcion;
    private final Enfermedad enfermedad;
    private Receta receta;

    //Constructor
    public Diagnostico( String codigo, String descripcion, Enfermedad enfermedad ) {

        this.codigo = codigo;
        this.descripcion = descripcion;
        this.enfermedad = enfermedad;

    }

    public Receta getReceta() {

        return receta;

    }

    //Asignar receta
    public void setReceta( Receta receta ) {

        this.receta = receta;

    }

    //Imprimir diagnostico
    @Override
    public String toString() {

        String texto = "DIAGNÓSTICO " + codigo
                + "\nDescripción: " + descripcion
                + "\n" + enfermedad;

        if ( receta == null ) {

            return texto + "\nSin receta";

        }

        return texto + "\n" + receta;

    }
}