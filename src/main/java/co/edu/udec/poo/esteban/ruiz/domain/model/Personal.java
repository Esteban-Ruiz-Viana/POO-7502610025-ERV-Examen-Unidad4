package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

//Medico o empleado
public abstract class Personal extends Persona {

    //Lista vacaciones
    private final List<PeriodoVacaciones> vacaciones = new ArrayList<>();

    //Datos heredados
    public Personal( String nombre, String direccion, String telefono, String poblacion,
                     String provincia, String codigoPostal, String nif, String numeroSeguridadSocial ) {

        super( nombre, direccion, telefono, poblacion, provincia, codigoPostal, nif, numeroSeguridadSocial );

    }

    //Agregar vacaciones
    public void agregarVacaciones( PeriodoVacaciones periodo ) {

        vacaciones.add( periodo );

    }

    //Ver vacaciones
    public List<PeriodoVacaciones> getVacaciones() {

        return vacaciones;

    }
}