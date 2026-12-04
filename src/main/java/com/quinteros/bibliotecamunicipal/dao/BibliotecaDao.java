package com.quinteros.bibliotecamunicipal.dao;

import com.quinteros.bibliotecamunicipal.model.Material;

import java.sql.SQLException;
import java.util.List;

public interface BibliotecaDao {
    List<Material> listar() throws BibliotecaDaoException;

    void crear(Material material) throws BibliotecaDaoException;

    void actualizar(Material material) throws BibliotecaDaoException;

    void eliminar(Long id) throws BibliotecaDaoException;
}