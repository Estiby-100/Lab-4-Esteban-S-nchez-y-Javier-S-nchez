/*
Nombres: Esteban Sánchez y Javier Sánchez
Clase: Video que representa un video en el sistema

Nota: Se utilizó ChatGPT únicamente para consulta de dudas puntuales,
revisión de estructura del código y corrección de sintaxis.
*/

// Video.java
import java.time.LocalDateTime;
import java.util.Set;

public class Video implements IContenido {
    private final int id;
    private final String titulo;
    private final String categoria;
    private final Set<String> etiquetas;
    private EstadoContenido estado;
    private final Usuario autor;
    private final String url;
    private final int duracionSegundos;
    private final LocalDateTime fechaCreacion;
    private LocalDateTime fechaPublicacion;

    public Video(int id, String titulo, String categoria, Set<String> etiquetas,
                 Usuario autor, String url, int duracionSegundos) {
        this.id = id;
        this.titulo = titulo;
        this.categoria = categoria;
        this.etiquetas = etiquetas;
        this.estado = EstadoContenido.BORRADOR;
        this.autor = autor;
        this.url = url;
        this.duracionSegundos = duracionSegundos;
        this.fechaCreacion = LocalDateTime.now();
        this.fechaPublicacion = null;
    }

    @Override public void publicar() {
        this.estado = EstadoContenido.PUBLICADO;
        this.fechaPublicacion = LocalDateTime.now();
        System.out.println("[Video] Publicado: " + titulo + " -> " + url);
    }

    @Override public void visualizar() {
        System.out.println("▶ Reproduciendo video: " + titulo + " (" + duracionSegundos + "s)");
        System.out.println("URL: " + url);
    }

    @Override public int getId() { return id; }
    @Override public String getTitulo() { return titulo; }
    @Override public String getCategoria() { return categoria; }
    @Override public Set<String> getEtiquetas() { return etiquetas; }
    @Override public EstadoContenido getEstado() { return estado; }
    @Override public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    @Override public LocalDateTime getFechaPublicacion() { return fechaPublicacion; }
    @Override public String getTipo() { return "VIDEO"; }

    @Override public String toString() {
        return "[Video#" + id + "] " + titulo + " (" + estado + ")";
    }
}
