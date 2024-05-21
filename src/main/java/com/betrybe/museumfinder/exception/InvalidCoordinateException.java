package com.betrybe.museumfinder.exception;

/**
 * A classe InvalidCoordinateException representa uma exceção que é lançada
 * quando uma coordenada inválida é fornecida.
 */
public class InvalidCoordinateException extends RuntimeException {

  public InvalidCoordinateException() {
    super("Coordenada inválida!");
  }

}