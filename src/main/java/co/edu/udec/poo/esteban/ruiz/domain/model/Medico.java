package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//Medico
public class Medico extends Personal {

    private final String numeroColegiado;
    private final CategoriaMedico categoria;
    private final List<HorarioConsulta> horarios = new ArrayList<>();
    private final List<PeriodoSustitucion> sustituciones = new ArrayList<>();

    //Constructor
    public Medico( String nombre, String direccion, String telefono, String poblacion, String provincia,
                   String codigoPostal, String nif, String numeroSeguridadSocial,
                   String numeroColegiado, CategoriaMedico categoria ) {

        super( nombre, direccion, telefono, poblacion, provincia, codigoPostal, nif, numeroSeguridadSocial );
        this.numeroColegiado = numeroColegiado;
        this.categoria = categoria;

    }

    public CategoriaMedico getCategoria() {

        return categoria;

    }

    public List<HorarioConsulta> getHorarios() {

        return horarios;

    }

    public List<PeriodoSustitucion> getSustituciones() {

        return sustituciones;

    }

    //Agregar horario
    public void agregarHorario( HorarioConsulta horario ) {

        horarios.add( horario );

    }

    //Nueva alta
    public void registrarAlta( LocalDate fecha ) {

        sustituciones.add( new PeriodoSustitucion( fecha ) );

    }

    //Baja de la ultima sustitucion
    public void registrarBaja( LocalDate fecha ) {

        if ( !sustituciones.isEmpty() ) {

            PeriodoSustitucion ultima = sustituciones.get( sustituciones.size() - 1 );
            ultima.setFechaBaja( fecha );

        }

    }

    //Ultima sustitucion sin baja
    public boolean estaEnFunciones() {

        if ( sustituciones.isEmpty() ) {

            return false;

        }

        PeriodoSustitucion ultima = sustituciones.get( sustituciones.size() - 1 );

        return ultima.getFechaBaja() == null;

    }

    //Imprimir medico
    @Override
    public String toString() {

        return "MÉDICO"
                + "\nCategoría: " + categoria
                + "\nNúmero de colegiado: " + numeroColegiado
                + "\n" + super.toString();

    }
}