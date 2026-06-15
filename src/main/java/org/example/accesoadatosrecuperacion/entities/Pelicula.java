package org.example.accesoadatosrecuperacion.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "Peliculas")
public class Pelicula {

    @Id
    private String id;

    /**
     * Título de la película.
     */
    private String titulo;

    /**
     * Nombre del director.
     */
    private String director;

    /**
     * Género de la película (Acción, Drama, etc.).
     */
    private String genero;

    /**
     * Año de estreno.
     */
    private Integer año;

    /**
     * Nota o puntuación de la película.
     */
    private Double puntuacion;
}