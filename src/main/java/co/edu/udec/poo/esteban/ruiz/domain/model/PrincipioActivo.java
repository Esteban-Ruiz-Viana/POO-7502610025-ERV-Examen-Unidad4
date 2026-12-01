package co.edu.udec.poo.esteban.ruiz.domain.model;

//Principio activo
public class PrincipioActivo {

    private final String nombre;

    //Constructor
    public PrincipioActivo( String nombre ) {

        this.nombre = nombre;

    }

    //Imprimir principio activo
    @Override
    public String toString() {

        return nombre;

    }
}