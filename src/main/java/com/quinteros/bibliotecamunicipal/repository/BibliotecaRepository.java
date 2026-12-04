package com.quinteros.bibliotecamunicipal.repository;

import com.quinteros.bibliotecamunicipal.dao.BibliotecaDaoException;
import com.quinteros.bibliotecamunicipal.model.Material;

import java.util.List;

public interface BibliotecaRepository {
    List<Material> obtenerMaterial() throws BibliotecaDaoException;
    Material buscarMaterialPorId(Long id) throws BibliotecaDaoException;
    void crearMaterial(Material material) throws BibliotecaDaoException;
    void actualizarMaterial(Long id, Material material) throws BibliotecaDaoException;
    void eliminarMaterial(Long id) throws BibliotecaDaoException;
}
