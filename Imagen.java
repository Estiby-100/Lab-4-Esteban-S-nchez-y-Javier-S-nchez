/*
Nombres: Esteban Sánchez y Javier Sánchez
Clase: Imagen que representa una imagen en el sistema

Nota: Se utilizó ChatGPT únicamente para consulta de dudas puntuales,
revisión de estructura del código y corrección de sintaxis.
*/

// Imagen.java
import java.time.LocalDateTime;
import java.util.Set;

public class Imagen implements IContenido {
    private final int id;
    private final String titulo;
    private final String categoria;
    private final Set<String> etiquetas;
    private EstadoContenido estado;
    private final Usuario autor;
    private final String url;
    private final String resolucion;
    private final LocalDateTime fechaCreacion;
    private LocalDateTime fechaPublicacion;

    public Imagen(int id, String titulo, String categoria, Set<String> etiquetas,
                  Usuario autor, String url, String resolucion) {
        this.id = id;
        this.titulo = titulo;
        this.categoria = categoria;
        this.etiquetas = etiquetas;
        this.estado = EstadoContenido.BORRADOR;
        this.autor = autor;
        this.url = url;
        this.resolucion = resolucion;
        this.fechaCreacion = LocalDateTime.now();
        this.fechaPublicacion = null;
    }

    @Override public void publicar() {
        this.estado = EstadoContenido.PUBLICADO;
        this.fechaPublicacion = LocalDateTime.now();
        System.out.println("[Imagen] Publicada: " + titulo + " (" + resolucion + ") -> " + url);
    }

    @Override public void visualizar() {
        System.out.println("🖼️ Mostrando imagen: " + titulo + " [" + resolucion + "]");
        System.out.println("URL: " + url);
    }

    @Override public int getId() { return id; }
    @Override public String getTitulo() { return titulo; }
    @Override public String getCategoria() { return categoria; }
    @Override public Set<String> getEtiquetas() { return etiquetas; }
    @Override public EstadoContenido getEstado() { return estado; }
    @Override public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    @Override public LocalDateTime getFechaPublicacion() { return fechaPublicacion; }
    @Override public String getTipo() { return "IMAGEN"; }

    @Override public String toString() {
        return "[Imagen#" + id + "] " + titulo + " (" + estado + ")";
    }
}

