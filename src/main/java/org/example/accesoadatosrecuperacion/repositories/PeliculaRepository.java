package org.example.accesoadatosrecuperacion.repositories;

import org.example.accesoadatosrecuperacion.entities.Pelicula;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PeliculaRepository extends MongoRepository<Pelicula, String> {

    /**
     * Busca todas las películas de un director concreto.
     */
    List<Pelicula> findByDirector(String director);

    /**
     * Busca las películas estrenadas a partir de un año indicado.
     */
    List<Pelicula> findByAñoGreaterThanEqual(Integer año);

    /**
     * Busca una película exacta por su título.
     */
    Optional<Pelicula> findByTitulo(String titulo);
}