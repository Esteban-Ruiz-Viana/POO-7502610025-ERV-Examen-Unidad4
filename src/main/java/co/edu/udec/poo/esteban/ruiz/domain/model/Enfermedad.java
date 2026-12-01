package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

//Enfermedad
public class Enfermedad {

    private final String nombre;
    private final String descripcion;
    private final List<Sintoma> sintomas = new ArrayList<>();

    //Constructor
    public Enfermedad( String nombre, String descripcion ) {

        this.nombre = nombre;
        this.descripcion = descripcion;

    }

    //Agregar sintoma
    public void agregarSintoma( Sintoma sintoma ) {

        sintomas.add( sintoma );

    }

    //Ver sintomas
    public List<Sintoma> getSintomas() {

        return sintomas;

    }

    //Imprimir enfermedad
    @Override
    public String toString() {

        return "ENFERMEDAD"
                + "\nNombre: " + nombre
                + "\nDescripción: " + descripcion
                + "\nSíntomas: " + sintomas;

    }
}