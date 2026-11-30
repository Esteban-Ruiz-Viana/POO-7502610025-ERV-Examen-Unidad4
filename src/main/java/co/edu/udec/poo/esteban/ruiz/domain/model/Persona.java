package co.edu.udec.poo.esteban.ruiz.domain.model;

//Datos comunes
public abstract class Persona {

    private final String nombre;
    private final String direccion;
    private final String telefono;
    private final String poblacion;
    private final String provincia;
    private final String codigoPostal;
    private final String nif;
    private final String numeroSeguridadSocial;

    //Guarda los datos al crear el objeto
    public Persona( String nombre, String direccion, String telefono, String poblacion,
                    String provincia, String codigoPostal, String nif, String numeroSeguridadSocial ) {

        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.poblacion = poblacion;
        this.provincia = provincia;
        this.codigoPostal = codigoPostal;
        this.nif = nif;
        this.numeroSeguridadSocial = numeroSeguridadSocial;

    }

    public String getNombre() {

        return nombre;

    }

    public String getNif() {

        return nif;

    }

    //Imprimir la persona
    @Override
    public String toString() {

        return "Nombre: " + nombre
                + "\nNIF: " + nif
                + "\nSeguridad social: " + numeroSeguridadSocial
                + "\nTeléfono: " + telefono
                + "\nDirección: " + direccion + ", " + poblacion + " (" + provincia + ")"
                + "\nCódigo postal: " + codigoPostal;

    }
}