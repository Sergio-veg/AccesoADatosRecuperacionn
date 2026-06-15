package org.example.accesoadatosrecuperacion.service;

import org.example.accesoadatosrecuperacion.entities.Pelicula;
import org.example.accesoadatosrecuperacion.repositories.PeliculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PeliculaService {

    private final PeliculaRepository repository;
    
    public PeliculaService(PeliculaRepository repository) {
        this.repository = repository;
    }

    /**
     * Guarda una película en la base de datos.
     */
    public Pelicula guardar(Pelicula pelicula) {
        return repository.save(pelicula);
    }

    /**
     * Busca una película por su ID.
     */
    public Optional<Pelicula> buscarPorId(String id) {
        return repository.findById(id);
    }

    /**
     * Busca una película exacta por su título.
     */
    public Optional<Pelicula> buscarPorTitulo(String titulo) {
        return repository.findByTitulo(titulo);
    }

    /**
     * Devuelve todas las películas de un director concreto.
     */
    public List<Pelicula> buscarPorDirector(String director) {
        return repository.findByDirector(director);
    }

    /**
     * Cuenta el número total de películas guardadas.
     */
    public long contarPeliculas() {
        return repository.count();
    }

    /**
     * Calcula y devuelve el nombre del director que tiene más películas.
     */
    public String obtenerDirectorTop() {
        List<Pelicula> todas = repository.findAll();

        return todas.stream()
                .collect(Collectors.groupingBy(Pelicula::getDirector, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No hay directores registrados");
    }

    /**
     * Devuelve las películas estrenadas desde un año concreto en adelante.
     */
    public List<Pelicula> buscarDesdeAño(Integer año) {
        return repository.findByAñoGreaterThanEqual(año);
    }

}