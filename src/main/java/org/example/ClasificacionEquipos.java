package org.example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ClasificacionEquipos {
    public static void porEquipos(Connection conexion){
        try (Statement st = conexion.createStatement()){
            String consulta = "SELECT E.NOMBRE AS EQUIPO, PAIS, SUM(PUNTOS) AS \"PUNTOS EQUIPO\"\n" +
                    "FROM EQUIPO E JOIN CICLISTA USING(ID_EQUIPO) JOIN PARTICIPACION USING(ID_CICLISTA)\n" +
                    "GROUP BY E.NOMBRE, PAIS\n" +
                    "ORDER BY SUM(PUNTOS) DESC";
            ResultSet rs = st.executeQuery(consulta);
            System.out.printf("%-35s %-20s %-10s%n", "EQUIPO", "PAIS", "PUNTOS");
            System.out.println("-".repeat(75));
            while (rs.next()) {
                System.out.printf("%-35s %-20s %-10d%n",
                        rs.getString(1),
                        rs.getString(2),
                        rs.getInt(3) );
//                System.out.println(rs.getString(1)
//                        + " --> " + rs.getString(2)
//                        + " --> " + rs.getInt(3));
            }
            System.out.println("-".repeat(75));
        } catch (Exception e){
            System.out.println("Error al consultar los ciclistas");
        }
    }
}
