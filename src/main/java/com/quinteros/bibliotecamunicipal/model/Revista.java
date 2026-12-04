package com.quinteros.bibliotecamunicipal.model;

import java.util.List;

public class Revista extends Material {

    public static final List<String> CATEGORIAS_VALIDAS = List.of("Tecnología", "Moda", "Deportes");

    private Boolean esMensual;
    private String categoria;

    public Revista(Long id, Boolean disponible, String titulo, Integer anioPublicacion,
                   Double costoReposicion, Boolean esMensual, String categoria) {
        super(id, disponible, titulo, anioPublicacion, costoReposicion);
        setEsMensual(esMensual);
        setCategoria(categoria);
    }

    // Getters y Setters
    public Boolean getEsMensual() { return esMensual; }
    public void setEsMensual(Boolean esMensual) {
        if (esMensual == null) throw new IllegalArgumentException("Debe indicar si es mensual.");
        this.esMensual = esMensual;
    }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) {
        if (categoria == null || !CATEGORIAS_VALIDAS.contains(categoria)) {
            throw new IllegalArgumentException("Categoría inválida. Opciones: " + CATEGORIAS_VALIDAS);
        }
        this.categoria = categoria;
    }}
