package org.example;

import oracle.net.jdbc.TNSAddress.SOException;

import java.sql.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /**
         * Conexión mediante Maven
         */
        try (Connection conn = DriverManager.getConnection(
                DBConfig.getUrl(),
                DBConfig.getUser(),
                DBConfig.getPassword())) {
            int opcion = -1;
            do {
                /**
                 * Menú en bucle hasta que se pulse la opción 0
                 */
                System.out.println("Elija una opción");
                System.out.println("1. Mostrar la clasificación por ciclista.");
                System.out.println("2. Mostrar la clasificación por equipo.");
                System.out.println("3. Mostrar las 3 carreras mas largas.");
                System.out.println("4. Mostrar las carreras mas largas que la media.");
                System.out.println("0. Salir.");
                try {
                    opcion = sc.nextInt();
                    sc.nextLine();
                /**
                 * Si opción no es numérico lanza la excepción
                 */
                }catch (InputMismatchException e) {
                    System.out.println("La opción ha de ser un número.");
                    sc.nextLine();
                }

                /**
                 * Cada opción llama a al metodo de la clase correspondiente
                 * y pasa por parámetro la conexión
                 */
                switch (opcion) {
                    case 1:
                        ClasificacionGeneral.porCiclista(conn);
                        break;
                    case 2:
                        ClasificacionEquipos.porEquipos(conn);
                        break;
                    case 3:
                        RankingEtapas.tresMasLargas(conn);
                        break;
                    case 4:
                        RankingEtapas.masLargasQueMedia(conn);
                        break;
                    case 0:
                        System.out.println("Hasta pronto!");
                        break;
                    default:
                        System.out.println("Opción no válida");
                        break;
                }
            }while (opcion != 0);
        /**
         * Si hay algún error en la conexión lanza esta excepción
         */
        } catch (SQLException e) {
            System.out.println("Error al conectar: " + e.getMessage());
        }
    }
}