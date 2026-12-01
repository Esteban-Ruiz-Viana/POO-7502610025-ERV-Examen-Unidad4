package co.edu.udec.poo.esteban.ruiz.UI;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

//Lectura del teclado
public class Entrada {

    private final Scanner scanner = new Scanner( System.in );

    //Leer texto
    public String texto( String mensaje ) {

        System.out.print( mensaje + ": " );

        return scanner.nextLine().trim();

    }

    //Leer numero entero
    public int entero( String mensaje ) {

        while ( true ) {

            try {

                return Integer.parseInt( texto( mensaje ) );

            } catch ( NumberFormatException e ) {

                System.out.println( "Escriba un número entero válido." );

            }

        }

    }

    //Leer fecha
    public LocalDate fecha( String mensaje ) {

        while ( true ) {

            try {

                return LocalDate.parse( texto( mensaje + " (aaaa-mm-dd)" ) );

            } catch ( DateTimeParseException e ) {

                System.out.println( "Fecha inválida. Ejemplo: 2026-12-01" );

            }

        }

    }

    //Leer hora
    public LocalTime hora( String mensaje ) {

        while ( true ) {

            try {

                return LocalTime.parse( texto( mensaje + " (hh:mm)" ) );

            } catch ( DateTimeParseException e ) {

                System.out.println( "Hora inválida. Ejemplo: 08:30" );

            }

        }

    }

    //Leer si o no
    public boolean siNo( String mensaje ) {

        return texto( mensaje + " (s/n)" ).equalsIgnoreCase( "s" );

    }

    //Elegir un objeto de una lista numerada (0 = cancelar)
    public <T> T elegir( String titulo, List<T> lista ) {

        if ( lista.isEmpty() ) {

            System.out.println( "No hay registros de: " + titulo + ". Cree uno primero." );

            return null;

        }

        System.out.println();
        System.out.println( "--- " + titulo + " ---" );

        for ( int i = 0; i < lista.size(); i++ ) {

            String texto = String.valueOf( lista.get( i ) );

            System.out.println( ( i + 1 ) + ". " + texto );

            //Separar solo si ocupa varias lineas
            if ( texto.contains( "\n" ) ) {

                System.out.println();

            }

        }

        System.out.println( "0. Cancelar" );
        System.out.println();

        int opcion;

        do {

            opcion = entero( "Elija un número" );

        } while ( opcion < 0 || opcion > lista.size() );

        //0 = cancelar
        if ( opcion == 0 ) {

            return null;

        }

        return lista.get( opcion - 1 );

    }
}