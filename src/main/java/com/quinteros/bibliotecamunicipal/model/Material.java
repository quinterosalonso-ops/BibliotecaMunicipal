package com.quinteros.bibliotecamunicipal.model;

public abstract class Material {
    private Long id;
    private Boolean disponible;
    private String titulo;
    private Integer anioPublicacion;
    private Double costoReposicion;

    public Material(Long id, Boolean disponible, String titulo, Integer anioPublicacion, Double costoReposicion) {
        this.id = id;
        setDisponible(disponible);
        setTitulo(titulo);
        setAnioPublicacion(anioPublicacion);
        setCostoReposicion(costoReposicion);
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        if (disponible == null) throw new IllegalArgumentException("La disponibilidad no puede ser nula.");
        this.disponible = disponible;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        this.titulo = titulo.trim();
    }

    public Integer getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(Integer anioPublicacion) {
        if (anioPublicacion == null) {
            throw new IllegalArgumentException("El año no debe estar vacío.");
        }
        this.anioPublicacion = anioPublicacion;
    }

    public Double getCostoReposicion() {
        return costoReposicion;
    }

    public void setCostoReposicion(Double costoReposicion) {
        if (costoReposicion == null || costoReposicion <= 0) {
            throw new IllegalArgumentException("El costo de reposición debe ser mayor a 0.");
        }
        this.costoReposicion = costoReposicion;
    }

    public String getEdicion() {
        return (anioPublicacion != null && anioPublicacion < 1990) ? "Edición Antigua" : "Edición Estándar";
    }
}

