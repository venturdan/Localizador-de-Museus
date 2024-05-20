package com.betrybe.museumfinder.dto;

import com.betrybe.museumfinder.model.Coordinate;

/**
 * DTO que representa um museu.
 * Contém informações básicas sobre o museu, como seu nome, descrição, endereço,
 * tipo de coleção, assunto, URL e coordenadas geográficas..
 */
public record MuseumDto(
    Long id,
    String name,
    String description,
    String address,
    String collectionType,
    String subject,
    String url,
    Coordinate coordinate
) {}
