package co.edu.udec.poo.esteban.ruiz.ui;

import co.edu.udec.poo.esteban.ruiz.domain.model.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Menu de consola
public class MenuPrincipal {

    private static final String[] ENTIDADES = {
            "Médico", "Empleado", "Paciente", "Vacaciones", "Horario de consulta",
            "Alta o baja de médico sustituto", "Cita", "Diagnóstico", "Enfermedad", "Síntoma",
            "Receta", "Medicamento dentro de una receta", "Medicamento", "Principio activo",
            "Laboratorio", "Contraindicación"
    };

    private final CentroSalud centro = new CentroSalud();
    private final Entrada in = new Entrada();

    //Menu principal
    public void iniciar() {

        boolean salir = false;

        while ( !salir ) {

            System.out.println( "\n=== CENTRO DE SALUD - HOSPITAL ===" );

            for ( int i = 0; i < ENTIDADES.length; i++ ) {

                System.out.println( ( i + 1 ) + ". " + ENTIDADES[i] );

            }

            System.out.println( "17. Consultas útiles" );
            System.out.println( "0. Salir" );
            System.out.println();

            int opcion = in.entero( "Opción" );

            if ( opcion == 0 ) {

                salir = true;

            } else if ( opcion >= 1 && opcion <= 16 ) {

                submenu( opcion );

            } else if ( opcion == 17 ) {

                consultas();

            } else {

                System.out.println( "Opción no válida." );

            }

        }

        System.out.println( "Hasta luego." );

    }

    //Crear, consultar o volver
    private void submenu( int entidad ) {

        System.out.println( "\n>> " + ENTIDADES[entidad - 1] );
        System.out.println();

        int accion = in.entero( "1 = Crear, 2 = Consultar, 0 = Volver" );

        if ( accion == 0 ) {

            return;

        } else if ( accion == 1 ) {

            crear( entidad );

        } else if ( accion == 2 ) {

            consultar( entidad );

        } else {

            System.out.println( "Opción no válida." );

        }

    }

    //Elegir que crear
    private void crear( int entidad ) {

        switch ( entidad ) {

            case 1 -> crearMedico();
            case 2 -> crearEmpleado();
            case 3 -> crearPaciente();
            case 4 -> crearVacaciones();
            case 5 -> crearHorario();
            case 6 -> crearAltaBaja();
            case 7 -> crearCita();
            case 8 -> crearDiagnostico();
            case 9 -> crearEnfermedad();
            case 10 -> crearSintoma();
            case 11 -> crearReceta();
            case 12 -> crearDetalleReceta();
            case 13 -> crearMedicamento();
            case 14 -> crearPrincipioActivo();
            case 15 -> crearLaboratorio();
            case 16 -> crearContraindicacion();
            default -> System.out.println( "Opción no válida." );

        }

    }

    //Elegir que consultar
    private void consultar( int entidad ) {

        switch ( entidad ) {

            case 1 -> mostrar( "Médicos", centro.getMedicos() );
            case 2 -> mostrar( "Empleados", centro.getEmpleados() );
            case 3 -> mostrar( "Pacientes", centro.getPacientes() );
            case 4 -> consultarVacaciones();
            case 5 -> consultarHorarios();
            case 6 -> consultarSustituciones();
            case 7 -> mostrar( "Citas", centro.getCitas() );
            case 8 -> mostrar( "Diagnósticos", centro.getDiagnosticos() );
            case 9 -> mostrar( "Enfermedades", centro.getEnfermedades() );
            case 10 -> mostrar( "Síntomas", centro.getSintomas() );
            case 11 -> mostrar( "Recetas", centro.getRecetas() );
            case 12 -> consultarDetalles();
            case 13 -> mostrar( "Medicamentos", centro.getMedicamentos() );
            case 14 -> mostrar( "Principios activos", centro.getPrincipiosActivos() );
            case 15 -> mostrar( "Laboratorios", centro.getLaboratorios() );
            case 16 -> mostrar( "Contraindicaciones", centro.getContraindicaciones() );
            default -> System.out.println( "Opción no válida." );

        }

    }

    //Mostrar una lista
    private void mostrar( String titulo, List<?> lista ) {

        System.out.println( "\n--- " + titulo + " (" + lista.size() + ") ---" );

        if ( lista.isEmpty() ) {

            System.out.println( "(vacío)" );

        }

        for ( Object elemento : lista ) {

            System.out.println( elemento );
            System.out.println();

        }

    }

    //Datos comunes de una persona
    private String[] datosPersona() {

        return new String[] {
                in.texto( "Nombre" ), in.texto( "Dirección" ), in.texto( "Teléfono" ), in.texto( "Población" ),
                in.texto( "Provincia" ), in.texto( "Código postal" ), in.texto( "NIF" ), in.texto( "Número de seguridad social" )
        };

    }

    // ---------- Crear ----------

    private void crearMedico() {

        String[] d = datosPersona();
        String colegiado = in.texto( "Número de colegiado" );
        CategoriaMedico categoria = in.elegir( "Categoría", Arrays.asList( CategoriaMedico.values() ) );

        if ( categoria == null ) {

            return;

        }

        centro.getMedicos().add( new Medico( d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], colegiado, categoria ) );
        System.out.println( "\nMédico creado correctamente." );

    }

    private void crearEmpleado() {

        String[] d = datosPersona();
        TipoEmpleado tipo = in.elegir( "Tipo de empleado", Arrays.asList( TipoEmpleado.values() ) );

        if ( tipo == null ) {

            return;

        }

        centro.getEmpleados().add( new Empleado( d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], tipo ) );
        System.out.println( "\nEmpleado creado correctamente." );

    }

    private void crearPaciente() {

        Medico medico = in.elegir( "Médico asignado", centro.getMedicos() );

        if ( medico == null ) {

            return;

        }

        String[] d = datosPersona();

        centro.getPacientes().add( new Paciente( d[0], d[1], d[2], d[3], d[4], d[5], d[6], d[7], medico ) );
        System.out.println( "\nPaciente creado correctamente." );

    }

    private void crearVacaciones() {

        Personal persona = in.elegir( "Personal", centro.getPersonal() );

        if ( persona == null ) {

            return;

        }

        LocalDate inicio = in.fecha( "Fecha de inicio" );
        LocalDate fin = in.fecha( "Fecha de fin" );
        boolean disfrutadas = in.siNo( "¿Ya fueron disfrutadas?" );

        persona.agregarVacaciones( new PeriodoVacaciones( inicio, fin, disfrutadas ) );
        System.out.println( "\nVacaciones registradas correctamente." );

    }

    private void crearHorario() {

        Medico medico = in.elegir( "Médicos", centro.getMedicos() );

        if ( medico == null ) {

            return;

        }

        int dia;

        do {

            dia = in.entero( "Día de la semana (1 = lunes ... 7 = domingo)" );

        } while ( dia < 1 || dia > 7 );

        LocalTime inicio = in.hora( "Hora de inicio" );
        LocalTime fin = in.hora( "Hora de fin" );

        medico.agregarHorario( new HorarioConsulta( DayOfWeek.of( dia ), inicio, fin ) );
        System.out.println( "\nHorario registrado correctamente." );

    }

    private void crearAltaBaja() {

        List<Medico> sustitutos = new ArrayList<>();

        for ( Medico m : centro.getMedicos() ) {

            if ( m.getCategoria() == CategoriaMedico.SUSTITUTO ) {

                sustitutos.add( m );

            }

        }

        Medico medico = in.elegir( "Médicos sustitutos", sustitutos );

        if ( medico == null ) {

            return;

        }

        int accion = in.entero( "1 = Registrar alta, 2 = Registrar baja" );

        if ( accion == 1 ) {

            medico.registrarAlta( in.fecha( "Fecha de alta" ) );
            System.out.println( "\nAlta registrada correctamente." );

        } else if ( accion == 2 ) {

            medico.registrarBaja( in.fecha( "Fecha de baja" ) );
            System.out.println( "\nBaja registrada correctamente." );

        } else {

            System.out.println( "Opción no válida." );

        }

    }

    private void crearCita() {

        Paciente paciente = in.elegir( "Pacientes", centro.getPacientes() );

        if ( paciente == null ) {

            return;

        }

        Medico medico = in.elegir( "Médicos", centro.getMedicos() );

        if ( medico == null ) {

            return;

        }

        LocalDate fecha = in.fecha( "Fecha de la cita" );
        LocalTime hora = in.hora( "Hora de la cita" );
        String ips = in.texto( "IPS" );
        String eps = in.texto( "EPS" );
        String consultorio = in.texto( "Consultorio" );

        centro.getCitas().add( new Cita( paciente, medico, fecha, hora, ips, eps, consultorio ) );
        System.out.println( "\nCita creada correctamente." );

    }

    private void crearDiagnostico() {

        Cita cita = in.elegir( "Citas", centro.getCitas() );

        if ( cita == null ) {

            return;

        }

        Enfermedad enfermedad = in.elegir( "Enfermedades", centro.getEnfermedades() );

        if ( enfermedad == null ) {

            return;

        }

        String codigo = in.texto( "Código del diagnóstico" );
        String descripcion = in.texto( "Descripción detallada" );
        Diagnostico diagnostico = new Diagnostico( codigo, descripcion, enfermedad );

        cita.setDiagnostico( diagnostico );
        centro.getDiagnosticos().add( diagnostico );
        System.out.println( "\nDiagnóstico creado correctamente." );

    }

    private void crearEnfermedad() {

        Enfermedad enfermedad = new Enfermedad( in.texto( "Nombre de la enfermedad" ), in.texto( "Descripción" ) );

        while ( in.siNo( "¿Asociar un síntoma?" ) ) {

            Sintoma sintoma = in.elegir( "Síntomas", centro.getSintomas() );

            if ( sintoma == null ) {

                break;

            }

            enfermedad.agregarSintoma( sintoma );

        }

        centro.getEnfermedades().add( enfermedad );
        System.out.println( "\nEnfermedad creada correctamente." );

    }

    private void crearSintoma() {

        centro.getSintomas().add( new Sintoma( in.texto( "Nombre del síntoma" ) ) );
        System.out.println( "\nSíntoma creado correctamente." );

    }

    private void crearReceta() {

        Diagnostico diagnostico = in.elegir( "Diagnósticos", centro.getDiagnosticos() );

        if ( diagnostico == null ) {

            return;

        }

        Receta receta = new Receta( in.texto( "Código de la receta" ) );

        diagnostico.setReceta( receta );
        centro.getRecetas().add( receta );
        System.out.println( "\nReceta creada correctamente." );

    }

    private void crearDetalleReceta() {

        Receta receta = in.elegir( "Recetas", centro.getRecetas() );

        if ( receta == null ) {

            return;

        }

        Medicamento medicamento = in.elegir( "Medicamentos", centro.getMedicamentos() );

        if ( medicamento == null ) {

            return;

        }

        int cantidad = in.entero( "Cantidad" );
        String dosis = in.texto( "Dosis" );
        LocalDate inicio = in.fecha( "Inicio del tratamiento" );
        LocalDate fin = in.fecha( "Fin del tratamiento" );

        receta.agregarDetalle( new DetalleReceta( medicamento, cantidad, dosis, inicio, fin ) );
        System.out.println( "\nMedicamento agregado a la receta correctamente." );

    }

    private void crearMedicamento() {

        Laboratorio laboratorio = in.elegir( "Laboratorios", centro.getLaboratorios() );

        if ( laboratorio == null ) {

            return;

        }

        Medicamento medicamento = new Medicamento(
                in.texto( "Nombre comercial" ), in.texto( "Nombre genérico" ), in.texto( "Marca" ),
                in.texto( "Presentación" ), in.siNo( "¿Es genérico?" ), in.texto( "Unidad" ),
                in.texto( "Dosis para adultos" ), in.texto( "Dosis para niños" ),
                in.siNo( "¿Requiere receta?" ), in.siNo( "¿Cubierto por el POS?" ),
                in.entero( "Unidades disponibles" ), laboratorio );

        while ( in.siNo( "¿Agregar un principio activo?" ) ) {

            PrincipioActivo principio = in.elegir( "Principios activos", centro.getPrincipiosActivos() );

            if ( principio == null ) {

                break;

            }

            medicamento.agregarPrincipioActivo( principio );

        }

        while ( in.siNo( "¿Agregar una contraindicación?" ) ) {

            Contraindicacion contraindicacion = in.elegir( "Contraindicaciones", centro.getContraindicaciones() );

            if ( contraindicacion == null ) {

                break;

            }

            medicamento.agregarContraindicacion( contraindicacion );

        }

        centro.getMedicamentos().add( medicamento );
        System.out.println( "\nMedicamento creado correctamente." );

    }

    private void crearPrincipioActivo() {

        centro.getPrincipiosActivos().add( new PrincipioActivo( in.texto( "Nombre del principio activo" ) ) );
        System.out.println( "\nPrincipio activo creado correctamente." );

    }

    private void crearLaboratorio() {

        centro.getLaboratorios().add( new Laboratorio( in.texto( "Nombre del laboratorio" ) ) );
        System.out.println( "\nLaboratorio creado correctamente." );

    }

    private void crearContraindicacion() {

        centro.getContraindicaciones().add( new Contraindicacion( in.texto( "Descripción de la contraindicación" ) ) );
        System.out.println( "\nContraindicación creada correctamente." );

    }

    // ---------- Consultar listas internas ----------

    private void consultarVacaciones() {

        Personal persona = in.elegir( "Personal", centro.getPersonal() );

        if ( persona != null ) {

            mostrar( "Vacaciones de " + persona.getNombre(), persona.getVacaciones() );

        }

    }

    private void consultarHorarios() {

        Medico medico = in.elegir( "Médicos", centro.getMedicos() );

        if ( medico != null ) {

            mostrar( "Horario de " + medico.getNombre(), medico.getHorarios() );

        }

    }

    private void consultarSustituciones() {

        Medico medico = in.elegir( "Médicos", centro.getMedicos() );

        if ( medico == null ) {

            return;

        }

        mostrar( "Altas y bajas de " + medico.getNombre(), medico.getSustituciones() );

        if ( medico.estaEnFunciones() ) {

            System.out.println( "Sustitución activa: SÍ (el médico está trabajando actualmente como sustituto)" );

        } else {

            System.out.println( "Sustitución activa: NO (el médico no está sustituyendo actualmente)" );

        }

    }

    private void consultarDetalles() {

        Receta receta = in.elegir( "Recetas", centro.getRecetas() );

        if ( receta != null ) {

            mostrar( "Medicamentos de la receta", receta.getDetalles() );

        }

    }

    // ---------- Consultas utiles ----------

    private void consultas() {

        System.out.println();
        System.out.println( "1 = Citas de hoy" );
        System.out.println( "2 = Pacientes de un médico" );
        System.out.println( "3 = Sustitutos en funciones" );
        System.out.println();

        int opcion = in.entero( "Opción" );

        if ( opcion == 1 ) {

            List<Cita> hoy = new ArrayList<>();

            for ( Cita cita : centro.getCitas() ) {

                if ( cita.getFecha().equals( LocalDate.now() ) ) {

                    hoy.add( cita );

                }

            }

            mostrar( "Citas de hoy", hoy );

        } else if ( opcion == 2 ) {

            Medico medico = in.elegir( "Médicos", centro.getMedicos() );

            if ( medico == null ) {

                return;

            }

            List<Paciente> asignados = new ArrayList<>();

            for ( Paciente paciente : centro.getPacientes() ) {

                if ( paciente.getMedicoAsignado() == medico ) {

                    asignados.add( paciente );

                }

            }

            mostrar( "Pacientes de " + medico.getNombre(), asignados );

        } else if ( opcion == 3 ) {

            List<Medico> enFunciones = new ArrayList<>();

            for ( Medico medico : centro.getMedicos() ) {

                if ( medico.getCategoria() == CategoriaMedico.SUSTITUTO && medico.estaEnFunciones() ) {

                    enFunciones.add( medico );

                }

            }

            mostrar( "Sustitutos en funciones", enFunciones );

        } else {

            System.out.println( "Opción no válida." );

        }

    }
}