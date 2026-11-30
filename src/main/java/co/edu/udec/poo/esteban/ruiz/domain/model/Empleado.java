package co.edu.udec.poo.esteban.ruiz.domain.model;

//Empleado del centro
public class Empleado extends Personal {

    private final TipoEmpleado tipo;

    //Constructor
    public Empleado( String nombre, String direccion, String telefono, String poblacion, String provincia,
                     String codigoPostal, String nif, String numeroSeguridadSocial, TipoEmpleado tipo ) {

        super( nombre, direccion, telefono, poblacion, provincia, codigoPostal, nif, numeroSeguridadSocial );
        this.tipo = tipo;

    }

    //Imprimir empleado
    @Override
    public String toString() {

        return "EMPLEADO"
                + "\nTipo: " + tipo
                + "\n" + super.toString();

    }
}
