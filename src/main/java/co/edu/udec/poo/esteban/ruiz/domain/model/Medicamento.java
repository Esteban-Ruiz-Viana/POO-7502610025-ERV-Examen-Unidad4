package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

//Medicamento
public class Medicamento {

    private final String nombreComercial;
    private final String nombreGenerico;
    private final String marca;
    private final String presentacion;
    private final boolean generico;
    private final String unidad;
    private final String dosisAdultos;
    private final String dosisNinos;
    private final boolean requiereReceta;
    private final boolean cubiertoPOS;
    private int unidadesDisponibles;
    private final Laboratorio laboratorio;
    private final List<PrincipioActivo> principiosActivos = new ArrayList<>();
    private final List<Contraindicacion> contraindicaciones = new ArrayList<>();

    //Constructor
    public Medicamento( String nombreComercial, String nombreGenerico, String marca, String presentacion,
                        boolean generico, String unidad, String dosisAdultos, String dosisNinos,
                        boolean requiereReceta, boolean cubiertoPOS, int unidadesDisponibles,
                        Laboratorio laboratorio ) {

        this.nombreComercial = nombreComercial;
        this.nombreGenerico = nombreGenerico;
        this.marca = marca;
        this.presentacion = presentacion;
        this.generico = generico;
        this.unidad = unidad;
        this.dosisAdultos = dosisAdultos;
        this.dosisNinos = dosisNinos;
        this.requiereReceta = requiereReceta;
        this.cubiertoPOS = cubiertoPOS;
        this.unidadesDisponibles = unidadesDisponibles;
        this.laboratorio = laboratorio;

    }

    public String getNombreComercial() {

        return nombreComercial;

    }

    //Agregar principio activo
    public void agregarPrincipioActivo( PrincipioActivo principio ) {

        principiosActivos.add( principio );

    }

    //Agregar contraindicacion
    public void agregarContraindicacion( Contraindicacion contraindicacion ) {

        contraindicaciones.add( contraindicacion );

    }

    //Imprimir medicamento
    @Override
    public String toString() {

        return "MEDICAMENTO"
                + "\nNombre comercial: " + nombreComercial
                + "\nNombre genérico: " + nombreGenerico
                + "\nMarca: " + marca
                + "\nPresentación: " + presentacion
                + "\nEs genérico: " + generico
                + "\nUnidad: " + unidad
                + "\nDosis adultos: " + dosisAdultos
                + "\nDosis niños: " + dosisNinos
                + "\nRequiere receta: " + requiereReceta
                + "\nCubierto por el POS: " + cubiertoPOS
                + "\nUnidades disponibles: " + unidadesDisponibles
                + "\nLaboratorio: " + laboratorio
                + "\nPrincipios activos: " + principiosActivos
                + "\nContraindicaciones: " + contraindicaciones;

    }
}