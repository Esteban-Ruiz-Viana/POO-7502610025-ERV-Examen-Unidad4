package co.edu.udec.poo.esteban.ruiz.domain.model;

//Paciente
public class Paciente extends Persona {

    private final Medico medicoAsignado;

    //Constructor
    public Paciente( String nombre, String direccion, String telefono, String poblacion, String provincia,
                     String codigoPostal, String nif, String numeroSeguridadSocial, Medico medicoAsignado ) {

        super( nombre, direccion, telefono, poblacion, provincia, codigoPostal, nif, numeroSeguridadSocial );
        this.medicoAsignado = medicoAsignado;

    }

    public Medico getMedicoAsignado() {

        return medicoAsignado;

    }

    //Imprimir paciente
    @Override
    public String toString() {

        return "PACIENTE"
                + "\n" + super.toString()
                + "\nMédico asignado: " + medicoAsignado.getNombre();

    }
}