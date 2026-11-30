package co.edu.udec.poo.esteban.ruiz.domain.model;

//Sintoma
public class Sintoma {

    private final String nombre;

    //Constructor
    public Sintoma( String nombre ) {

        this.nombre = nombre;

    }

    //Imprimir sintoma
    @Override
    public String toString() {

        return nombre;

    }
}