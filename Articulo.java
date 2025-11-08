/*
Nombres: Esteban Sánchez y Javier Sánchez
Clase: Articulo que representa un artículo en el sistema 

Nota: Se utilizó ChatGPT únicamente para consulta de dudas puntuales,
revisión de estructura del código y corrección de sintaxis.
*/

// Articulo.java
import java.time.LocalDateTime;
import java.util.Set;

public class Articulo implements IContenido {
    private final int id;
    private final String titulo;
    private final String categoria;
    private final Set<String> etiquetas;
    private EstadoContenido estado;
    private final Usuario autor;
    private final String cuerpo;
    private final LocalDateTime fechaCreacion;
    private LocalDateTime fechaPublicacion;

    public Articulo(int id, String titulo, String categoria, Set<String> etiquetas,
                    Usuario autor, String cuerpo) {
        this.id = id;
        this.titulo = titulo;
        this.categoria = categoria;
        this.etiquetas = etiquetas;
        this.estado = EstadoContenido.BORRADOR;
        this.autor = autor;
        this.cuerpo = cuerpo;
        this.fechaCreacion = LocalDateTime.now();
        this.fechaPublicacion = null;
    }

    @Override public void publicar() {  
        this.estado = EstadoContenido.PUBLICADO;
        this.fechaPublicacion = LocalDateTime.now();
        System.out.println("[Artículo] Publicado: " + titulo);
    }

    @Override public void visualizar() {
        System.out.println("=== Artículo: " + titulo + " ===");
        System.out.println(cuerpo);
    }

    @Override public int getId() { return id; }
    @Override public String getTitulo() { return titulo; }
    @Override public String getCategoria() { return categoria; }
    @Override public Set<String> getEtiquetas() { return etiquetas; }
    @Override public EstadoContenido getEstado() { return estado; }
    @Override public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    @Override public LocalDateTime getFechaPublicacion() { return fechaPublicacion; }
    @Override public String getTipo() { return "ARTICULO"; }

    @Override public String toString() {
        return "[Artículo#" + id + "] " + titulo + " (" + estado + ")";
    }
}

