package com.quinteros.bibliotecamunicipal.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatosIniciales {
    private DatosIniciales() {
    }

    public static void cargar() throws SQLException {
        try (Connection conn = ConexionDB.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM MATERIAL")) {

            if (rs.next() && rs.getInt(1) > 0) {
                return;
            }

            String sql = "INSERT INTO MATERIAL (tipo_material, titulo, anio_publicacion, costo_reposicion, disponible, "
                    + "tiene_tapa_dura, genero, es_mensual, categoria) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            Object[][] datos = {
                    {"LIBRO", "Cien años de soledad", 1967, 18500.0, true, true, "Novela", null, null},
                    {"LIBRO", "La casa de los espíritus", 1982, 16000.0, true, false, "Novela", null, null},
                    {"LIBRO", "Subterra", 1904, 11500.0, false, false, "Novela", null, null},
                    {"LIBRO", "El laberinto de la soledad", 1950, 14000.0, true, false, "Ensayo", null, null},
                    {"LIBRO", "Sapiens: De animales a dioses", 2011, 22000.0, true, true, "Ensayo", null, null},
                    {"LIBRO", "Breve historia del tiempo", 1988, 19500.0, true, true, "Ciencia", null, null},
                    {"LIBRO", "El origen de las especies", 1859, 25000.0, false, true, "Ciencia", null, null},
                    {"LIBRO", "M.E.R.A - Conociendo el universo", 2050, 25000.0, false, true, "Ciencia", null, null},
                    {"REVISTA", "WIRED Edición Especial IA", 2024, 8500.0, true, null, null, true, "Tecnología"},
                    {"REVISTA", "MIT Technology Review", 2025, 9200.0, true, null, null, false, "Tecnología"},
                    {"REVISTA", "Vogue Latinoamérica", 2024, 7500.0, true, null, null, true, "Moda"},
                    {"REVISTA", "Elle Colección Otoño", 2023, 6800.0, false, null, null, false, "Moda"},
                    {"REVISTA", "El Gráfico Edición Histórica", 1986, 12000.0, true, null, null, false, "Deportes"}
            };

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (Object[] fila : datos) {
                    for (int i = 0; i < fila.length; i++) {
                        ps.setObject(i + 1, fila[i]);
                    }
                    ps.addBatch();
                }
                ps.executeBatch();
            }
        }
    }
}
