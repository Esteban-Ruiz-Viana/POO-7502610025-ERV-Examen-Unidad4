package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.time.LocalDate;
import java.time.LocalTime;

//Cita medica
public class Cita {

    private final Paciente paciente;
    private final Medico medico;
    private final LocalDate fecha;
    private final LocalTime hora;
    private final String ips;
    private final String eps;
    private final String consultorio;
    private Diagnostico diagnostico;

    //Constructor
    public Cita( Paciente paciente, Medico medico, LocalDate fecha, LocalTime hora,
                 String ips, String eps, String consultorio ) {

        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.hora = hora;
        this.ips = ips;
        this.eps = eps;
        this.consultorio = consultorio;

    }

    public Paciente getPaciente() {

        return paciente;

    }

    public Medico getMedico() {

        return medico;

    }

    public LocalDate getFecha() {

        return fecha;

    }

    public Diagnostico getDiagnostico() {

        return diagnostico;

    }

    //Registrar diagnostico
    public void setDiagnostico( Diagnostico diagnostico ) {

        this.diagnostico = diagnostico;

    }

    //Imprimir cita
    @Override
    public String toString() {

        String texto = "CITA"
                + "\nFecha: " + fecha + " " + hora
                + "\nPaciente: " + paciente.getNombre()
                + "\nMédico: " + medico.getNombre()
                + "\nIPS: " + ips
                + "\nEPS: " + eps
                + "\nConsultorio: " + consultorio;

        if ( diagnostico == null ) {

            return texto + "\nSin diagnóstico";

        }

        return texto + "\n" + diagnostico;

    }
}