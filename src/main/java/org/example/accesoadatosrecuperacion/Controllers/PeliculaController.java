package org.example.accesoadatosrecuperacion.Controllers;

import org.example.accesoadatosrecuperacion.entities.Pelicula;
import org.example.accesoadatosrecuperacion.service.PeliculaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador web para manejar las peticiones de películas.
 */
@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final PeliculaService service;

    /**
     * Constructor que enlaza el servicio con el controlador.
     */
    public PeliculaController(PeliculaService service) {
        this.service = service;
    }

    /**
     * Guarda una nueva película en la base de datos.
     */
    @PostMapping
    public ResponseEntity<Pelicula> agregarPelicula(@RequestBody Pelicula pelicula) {
        Pelicula nueva = service.guardar(pelicula);
        return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
    }

    /**
     * Busca y devuelve una película usando su ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Pelicula> obtenerDetalles(@PathVariable String id) {
        Optional<Pelicula> peli = service.buscarPorId(id);
        return peli.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Busca y devuelve una película usando su título exacto.
     */
    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<Pelicula> obtenerPorTitulo(@PathVariable String titulo) {
        Optional<Pelicula> peli = service.buscarPorTitulo(titulo);
        return peli.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Devuelve todas las películas de un director concreto.
     */
    @GetMapping("/director/{director}")
    public ResponseEntity<List<Pelicula>> listarPorDirector(@PathVariable String director) {
        List<Pelicula> lista = service.buscarPorDirector(director);
        return ResponseEntity.ok(lista);
    }

    /**
     * Devuelve la cantidad total de películas guardadas.
     */
    @GetMapping("/stats/total")
    public ResponseEntity<Long> obtenerTotal() {
        return ResponseEntity.ok(service.contarPeliculas());
    }

    /**
     * Devuelve el nombre del director que tiene más películas.
     */
    @GetMapping("/stats/top-director")
    public ResponseEntity<String> obtenerDirectorTop() {
        return ResponseEntity.ok(service.obtenerDirectorTop());
    }

    /**
     * Devuelve las películas estrenadas desde un año concreto en adelante.
     */
    @GetMapping("/desde/{año}")
    public ResponseEntity<List<Pelicula>> listarDesdeAño(@PathVariable Integer año) {
        List<Pelicula> lista = service.buscarDesdeAño(año);
        return ResponseEntity.ok(lista);
    }
}