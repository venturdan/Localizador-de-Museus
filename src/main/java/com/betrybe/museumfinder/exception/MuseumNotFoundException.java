package com.betrybe.museumfinder.exception;

/**
 * A classe MuseumNotFoundException representa uma exceção que é lançada
 * quando um museu não é encontrado.
 */
public class MuseumNotFoundException extends RuntimeException {

  public MuseumNotFoundException() {
    super("Museu não encontrado!");
  }

}