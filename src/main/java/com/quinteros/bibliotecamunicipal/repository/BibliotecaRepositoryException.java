package com.quinteros.bibliotecamunicipal.repository;

public class BibliotecaRepositoryException extends RuntimeException {
  public BibliotecaRepositoryException(String message) {
    super(message);
  }
  public BibliotecaRepositoryException(String message, Throwable cause) {
    super(message, cause);
  }
}
