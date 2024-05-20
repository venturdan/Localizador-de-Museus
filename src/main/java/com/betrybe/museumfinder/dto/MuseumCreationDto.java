package com.betrybe.museumfinder.dto;

import com.betrybe.museumfinder.model.Coordinate;

/**
 * (DTO) usado para a criação de um novo museu.
 * Contém informações básicas necessárias para a criação de um museu, como nome, descrição,
 * endereço, tipo de coleção, assunto, URL e coordenadas.
 */

public record MuseumCreationDto(
    String name,
    String description,
    String address,
    String collectionType,
    String subject,
    String url,
    Coordinate coordinate
) {}
