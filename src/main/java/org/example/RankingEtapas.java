package org.example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RankingEtapas {

    public static void tresMasLargas(Connection conexion){
        try (Statement st = conexion.createStatement()){
            String consulta = "SELECT NUMERO, ORIGEN, DESTINO, DISTANCIA_KM, FECHA\n" +
                    "FROM ETAPA\n" +
                    "ORDER BY DISTANCIA_KM DESC\n" +
                    "FETCH FIRST 3 ROW ONLY";
            ResultSet rs = st.executeQuery(consulta);
            //Lamo al metodo y paso por parámetro resultado
            mostrarPorPantalla(rs);
        } catch (Exception e){
            System.out.println("Error al consultar los ciclistas");
        }
    }

    /**
     * Metodo usado por otras las 2 consultas
     * Creado para no repetir código
     * @param rs
     * @throws SQLException
     */
    private static void mostrarPorPantalla(ResultSet rs) throws SQLException {
        System.out.printf("%-5s %-25s %-25s %-12s %-12s%n",
                "NUM" , "ORIGEN", "DESTINO", "DISTANCIA", "FECHA");
        System.out.println("-".repeat(85));
        while (rs.next()) {
            //% → campo
            //5 → tamaño fijo, rellena con espacios en blanco
            //d → numero entero     s → texto       f → decimal
            //- → alineación izquierda, sin él derecha
            //%n → salto de línea
            System.out.printf("%-5d %-25s %-25s %-12d %-12s%n",
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getInt(4),
                    rs.getDate(5));
        }
        System.out.println("-".repeat(85));
    }

    public static void masLargasQueMedia(Connection conexion){
        try (Statement st = conexion.createStatement()){
            String consulta = "SELECT NUMERO, ORIGEN, DESTINO, DISTANCIA_KM, FECHA\n" +
                    "FROM ETAPA\n" +
                    "WHERE DISTANCIA_KM > (SELECT AVG(DISTANCIA_KM)\n" +
                    "                        FROM ETAPA)\n" +
                    "ORDER BY DISTANCIA_KM DESC";
            ResultSet rs = st.executeQuery(consulta);
            //Lamo al metodo y paso por parámetro el resultado
            mostrarPorPantalla(rs);
        } catch (Exception e){
            System.out.println("Error al consultar los ciclistas");
        }
    }
}
