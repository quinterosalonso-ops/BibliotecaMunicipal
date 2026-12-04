package com.quinteros.bibliotecamunicipal.model;

import java.util.List;

public class Libro extends Material {

    public static final List<String> GENEROS_VALIDOS = List.of("Novela", "Ensayo", "Ciencia");

    private Boolean tieneTapaDura;
    private String genero;

    public Libro(Long id, Boolean disponible, String titulo, Integer anioPublicacion, Double costoReposicion, Boolean tieneTapaDura, String genero) {
        super(id, disponible, titulo, anioPublicacion, costoReposicion);
        setTieneTapaDura(tieneTapaDura);
        setGenero(genero);
    }

    // Getters y Setters
    public Boolean getTieneTapaDura() {
        return tieneTapaDura;
    }

    public void setTieneTapaDura(Boolean tieneTapaDura) {
        if (tieneTapaDura == null) throw new IllegalArgumentException("Debe indicar si tiene tapa dura.");
        this.tieneTapaDura = tieneTapaDura;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (genero == null || !GENEROS_VALIDOS.contains(genero)) {
            throw new IllegalArgumentException("Género inválido. Opciones: " + GENEROS_VALIDOS);
        }
        this.genero = genero;
    }
}
