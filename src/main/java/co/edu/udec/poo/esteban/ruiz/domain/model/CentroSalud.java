package co.edu.udec.poo.esteban.ruiz.domain.model;

import java.util.ArrayList;
import java.util.List;

//Datos en memoria
public class CentroSalud {

    private final List<Medico> medicos = new ArrayList<>();
    private final List<Empleado> empleados = new ArrayList<>();
    private final List<Paciente> pacientes = new ArrayList<>();
    private final List<Cita> citas = new ArrayList<>();
    private final List<Diagnostico> diagnosticos = new ArrayList<>();
    private final List<Enfermedad> enfermedades = new ArrayList<>();
    private final List<Sintoma> sintomas = new ArrayList<>();
    private final List<Receta> recetas = new ArrayList<>();
    private final List<Medicamento> medicamentos = new ArrayList<>();
    private final List<Laboratorio> laboratorios = new ArrayList<>();
    private final List<PrincipioActivo> principiosActivos = new ArrayList<>();
    private final List<Contraindicacion> contraindicaciones = new ArrayList<>();

    public List<Medico> getMedicos() {

        return medicos;

    }

    public List<Empleado> getEmpleados() {

        return empleados;

    }

    public List<Paciente> getPacientes() {

        return pacientes;

    }

    public List<Cita> getCitas() {

        return citas;

    }

    public List<Diagnostico> getDiagnosticos() {

        return diagnosticos;

    }

    public List<Enfermedad> getEnfermedades() {

        return enfermedades;

    }

    public List<Sintoma> getSintomas() {

        return sintomas;

    }

    public List<Receta> getRecetas() {

        return recetas;

    }

    public List<Medicamento> getMedicamentos() {

        return medicamentos;

    }

    public List<Laboratorio> getLaboratorios() {

        return laboratorios;

    }

    public List<PrincipioActivo> getPrincipiosActivos() {

        return principiosActivos;

    }

    public List<Contraindicacion> getContraindicaciones() {

        return contraindicaciones;

    }

    //Medicos y empleados juntos
    public List<Personal> getPersonal() {

        List<Personal> todos = new ArrayList<>( medicos );
        todos.addAll( empleados );

        return todos;

    }
}