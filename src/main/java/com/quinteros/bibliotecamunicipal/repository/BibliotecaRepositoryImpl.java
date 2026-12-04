package com.quinteros.bibliotecamunicipal.repository;

import com.quinteros.bibliotecamunicipal.dao.BibliotecaDao;
import com.quinteros.bibliotecamunicipal.dao.BibliotecaDaoImpl;
import com.quinteros.bibliotecamunicipal.model.Material;

import java.util.List;

public class BibliotecaRepositoryImpl implements BibliotecaRepository {

    private final BibliotecaDao bibliotecaDao;

    public BibliotecaRepositoryImpl() {
        this.bibliotecaDao = new BibliotecaDaoImpl();
    }

    public BibliotecaRepositoryImpl(BibliotecaDao dao) {
        this.bibliotecaDao = dao;
    }

    @Override
    public List<Material> obtenerMaterial() throws BibliotecaRepositoryException {
        return bibliotecaDao.listar();
    }

    @Override
    public Material buscarMaterialPorId(Long id) throws BibliotecaRepositoryException {
        if (id == null) {
            throw new BibliotecaRepositoryException("El ID para buscar no puede ser nulo.");
        }
        return bibliotecaDao.listar().stream()
                .filter(m -> m.getId() != null && m.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void crearMaterial(Material material) throws BibliotecaRepositoryException {
        if (material == null) {
            throw new BibliotecaRepositoryException("El material a crear no puede ser nulo.");
        }
        bibliotecaDao.crear(material);
    }

    @Override
    public void actualizarMaterial(Long id, Material material) throws BibliotecaRepositoryException {
        if (id == null || material == null) {
            throw new BibliotecaRepositoryException("El ID y el material son obligatorios para actualizar.");
        }
        material.setId(id);
        bibliotecaDao.actualizar(material);
    }

    @Override
    public void eliminarMaterial(Long id) throws BibliotecaRepositoryException {
        if (id == null) {
            throw new BibliotecaRepositoryException("El ID no puede ser nulo para eliminar.");
        }
        bibliotecaDao.eliminar(id);
    }
}
