package co.edu.udec.poo.esteban.ruiz.domain.model;

//Laboratorio
public class Laboratorio {

    private final String nombre;

    //Constructor
    public Laboratorio( String nombre ) {

        this.nombre = nombre;

    }

    //Imprimir laboratorio
    @Override
    public String toString() {

        return nombre;

    }
}