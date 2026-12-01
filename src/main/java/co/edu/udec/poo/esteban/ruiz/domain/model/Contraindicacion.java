package co.edu.udec.poo.esteban.ruiz.domain.model;

//Contraindicacion
public class Contraindicacion {

    private final String descripcion;

    //Constructor
    public Contraindicacion( String descripcion ) {

        this.descripcion = descripcion;

    }

    //Imprimir contraindicacion
    @Override
    public String toString() {

        return descripcion;

    }
}