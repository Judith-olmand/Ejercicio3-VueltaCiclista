package org.example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ClasificacionGeneral {
    public static void porCiclista(Connection conexion){
        try (Statement st = conexion.createStatement()){
            String consulta = "SELECT C.NOMBRE AS CICLISTA, E.NOMBRE AS EQUIPO, SUM(PUNTOS) AS \"PUNTOS TOTALES\"\n" +
                    "FROM CICLISTA C JOIN EQUIPO E USING(ID_EQUIPO) JOIN PARTICIPACION USING(ID_CICLISTA)\n" +
                    "GROUP BY C.NOMBRE, E.NOMBRE\n" +
                    "ORDER BY SUM(PUNTOS) DESC\n" +
                    "FETCH FIRST 10 ROW ONLY";
            ResultSet rs = st.executeQuery(consulta);
            /**
             * Muestro los resultados en formato tabla
             * estableciendo un ancho de campo que será llenado con espacios
             * en blanco. - Alineado a la izquierda
             * %n salto de linea
             */
            System.out.printf("%-20s %-30s %-10s%n", "CICLISTA", "EQUIPO", "PUNTOS");
            System.out.println("-".repeat(75));
            /**
             * Muestro los resultados sin añadirlos a ninguna variable
             */
            while (rs.next()) {
                System.out.printf("%-20s %-30s %-10d%n",
                        rs.getString(1),
                        rs.getString(2),
                        rs.getInt(3) );
//                System.out.println(rs.getString(1)
//                + " --> " + rs.getString(2)
//                + " --> " + rs.getInt(3));
            }
            System.out.println("-".repeat(75));
        } catch (Exception e){
            System.out.println("Error al consultar los ciclistas");
        }
    }
}
