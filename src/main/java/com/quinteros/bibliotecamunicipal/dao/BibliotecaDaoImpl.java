package com.quinteros.bibliotecamunicipal.dao;

import com.quinteros.bibliotecamunicipal.database.ConexionDB;
import com.quinteros.bibliotecamunicipal.model.Libro;
import com.quinteros.bibliotecamunicipal.model.Material;
import com.quinteros.bibliotecamunicipal.model.Revista;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaDaoImpl implements BibliotecaDao {

    private static final String LISTAR =
            "SELECT material_id, tipo_material, titulo, anio_publicacion, costo_reposicion, " +
                    "disponible, tiene_tapa_dura, genero, es_mensual, categoria " +
                    "FROM MATERIAL ORDER BY material_id";

    private static final String CREAR =
            "INSERT INTO MATERIAL (tipo_material, titulo, anio_publicacion, costo_reposicion, " +
                    "disponible, tiene_tapa_dura, genero, es_mensual, categoria) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String ACTUALIZAR =
            "UPDATE MATERIAL SET tipo_material = ?, titulo = ?, anio_publicacion = ?, " +
                    "costo_reposicion = ?, disponible = ?, tiene_tapa_dura = ?, genero = ?, " +
                    "es_mensual = ?, categoria = ? WHERE material_id = ?";

    private static final String ELIMINAR =
            "DELETE FROM MATERIAL WHERE material_id = ?";


    @Override
    public List<Material> listar() throws BibliotecaDaoException {
        List<Material> materiales = new ArrayList<>();

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(LISTAR);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Long id = rs.getLong("material_id");
                String tipoMaterial = rs.getString("tipo_material");
                String titulo = rs.getString("titulo");
                Integer anioPublicacion = rs.getInt("anio_publicacion");
                Double costoReposicion = rs.getDouble("costo_reposicion");
                Boolean disponible = rs.getBoolean("disponible");

                if ("LIBRO".equals(tipoMaterial)) {
                    Boolean tieneTapaDura = rs.getBoolean("tiene_tapa_dura");
                    String genero = rs.getString("genero");
                    materiales.add(new Libro(id, disponible, titulo, anioPublicacion, costoReposicion, tieneTapaDura, genero));
                } else if ("REVISTA".equals(tipoMaterial)) {
                    Boolean esMensual = rs.getBoolean("es_mensual");
                    String categoria = rs.getString("categoria");
                    materiales.add(new Revista(id, disponible, titulo, anioPublicacion, costoReposicion, esMensual, categoria));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error SQL:" + e.getMessage());
            throw new BibliotecaDaoException("Error al listar los materiales" + e.getMessage());
        }
        return materiales;
    }

    @Override
    public void crear(Material material) throws BibliotecaDaoException {
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(CREAR)) {

            ps.setString(2, material.getTitulo());
            ps.setInt(3, material.getAnioPublicacion());
            ps.setDouble(4, material.getCostoReposicion());
            ps.setBoolean(5, material.getDisponible());

            if (material instanceof Libro) {
                Libro libro = (Libro) material;
                ps.setString(1, "LIBRO");
                ps.setBoolean(6, libro.getTieneTapaDura());
                ps.setString(7, libro.getGenero());
                ps.setNull(8, Types.BOOLEAN);
                ps.setNull(9, Types.VARCHAR);
            } else if (material instanceof Revista) {
                Revista revista = (Revista) material;
                ps.setString(1, "REVISTA");
                ps.setNull(6, Types.BOOLEAN);
                ps.setNull(7, Types.VARCHAR);
                ps.setBoolean(8, revista.getEsMensual());
                ps.setString(9, revista.getCategoria());
            } else {
                throw new SQLException("Tipo de material no soportado: " + material.getClass().getName());
            }

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new BibliotecaDaoException("Error al crear el material" + e);
        }
    }

    @Override
    public void actualizar(Material material) throws BibliotecaDaoException {
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(ACTUALIZAR)) {

            ps.setString(2, material.getTitulo());
            ps.setInt(3, material.getAnioPublicacion());
            ps.setDouble(4, material.getCostoReposicion());
            ps.setBoolean(5, material.getDisponible());

            if (material instanceof Libro) {
                Libro libro = (Libro) material;
                ps.setString(1, "LIBRO");
                ps.setBoolean(6, libro.getTieneTapaDura());
                ps.setString(7, libro.getGenero());
                ps.setNull(8, Types.BOOLEAN);
                ps.setNull(9, Types.VARCHAR);
            } else if (material instanceof Revista) {
                Revista revista = (Revista) material;
                ps.setString(1, "REVISTA");
                ps.setNull(6, Types.BOOLEAN);
                ps.setNull(7, Types.VARCHAR);
                ps.setBoolean(8, revista.getEsMensual());
                ps.setString(9, revista.getCategoria());
            } else {
                throw new SQLException("Tipo de material no soportado: " + material.getClass().getName());
            }

            ps.setLong(10, material.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new BibliotecaDaoException("Error al actualizar el material" + e);
        }
    }

    @Override
    public void eliminar(Long id) throws BibliotecaDaoException {
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(ELIMINAR)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new BibliotecaDaoException("Error al eliminar el material" + e);
        }
    }
}