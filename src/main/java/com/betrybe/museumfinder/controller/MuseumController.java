package com.betrybe.museumfinder.controller;

import com.betrybe.museumfinder.dto.MuseumCreationDto;
import com.betrybe.museumfinder.dto.MuseumDto;
import com.betrybe.museumfinder.exception.MuseumNotFoundException;
import com.betrybe.museumfinder.model.Coordinate;
import com.betrybe.museumfinder.model.Museum;
import com.betrybe.museumfinder.service.MuseumServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador responsável por gerenciar as operações relacionadas aos museus.
 */
@RestController
@RequestMapping("/museums")
public class MuseumController {

  private final MuseumServiceInterface museumService;

  /**
   * Construtor que injeta a dependência do serviço de museus.
   *
   * @param museumService o serviço de museus a ser injetado
   */
  @Autowired
  public MuseumController(MuseumServiceInterface museumService) {
    this.museumService = museumService;
  }

  /**
   * Cria um novo museu.
   */
  @PostMapping
  public ResponseEntity<Museum> createMuseum(@RequestBody MuseumCreationDto museumDto) {
    Museum museum = new Museum();
    museum.setName(museumDto.name());
    museum.setDescription(museumDto.description());
    museum.setAddress(museumDto.address());
    museum.setCollectionType(museumDto.collectionType());
    museum.setSubject(museumDto.subject());
    museum.setUrl(museumDto.url());
    museum.setCoordinate(museumDto.coordinate());

    Museum createdMuseum = museumService.createMuseum(museum);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdMuseum);
  }

  /**
   * Retorna o museu mais próximo de uma localização especificada dentro de uma distância máxima.
   */
  @GetMapping("/closest")
  public ResponseEntity<MuseumDto> getClosestMuseum(
      @RequestParam(name = "lat") double latitude,
      @RequestParam(name = "lng") double longitude,
      @RequestParam(name = "max_dist_km") double maxDistance) {

    Coordinate coordinate = new Coordinate(latitude, longitude);
    Museum closestMuseum = museumService.getClosestMuseum(coordinate, maxDistance);

    if (closestMuseum == null) {
      throw new MuseumNotFoundException();
    }

    MuseumDto museumDto = new MuseumDto(
        closestMuseum.getId(),
        closestMuseum.getName(),
        closestMuseum.getDescription(),
        closestMuseum.getAddress(),
        closestMuseum.getCollectionType(),
        closestMuseum.getSubject(),
        closestMuseum.getUrl(),
        closestMuseum.getCoordinate()
    );

    return ResponseEntity.ok(museumDto);
  }

  /**
   * Retorna os dados de um museu específico a partir do seu ID.
   */
  @GetMapping("/{id}")
  public ResponseEntity<MuseumDto> getMuseumById(@PathVariable Long id) {
    Museum museum = museumService.getMuseum(id);
    MuseumDto museumDto = new MuseumDto(
        museum.getId(),
        museum.getName(),
        museum.getDescription(),
        museum.getAddress(),
        museum.getCollectionType(),
        museum.getSubject(),
        museum.getUrl(),
        museum.getCoordinate()
    );
    return ResponseEntity.ok(museumDto);
  }
}
