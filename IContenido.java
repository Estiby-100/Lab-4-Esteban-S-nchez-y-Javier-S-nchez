/*
Nombres: Esteban Sánchez y Javier Sánchez
Clase: IContenido que define el contrato general para todos los tipos de contenido del sistema
(artículos, videos e imágenes). Es la base del polimorfismo, ya que cada clase que la
implementa define su propio comportamiento para publicar y visualizar contenido.
Laboratorio 4 - Polimorfismo

Nota: Se utilizó ChatGPT únicamente para consulta de dudas puntuales,
revisión de estructura del código y corrección de sintaxis.
*/

// IContenido.java
import java.time.LocalDateTime;
import java.util.Set;

public interface IContenido {
    void publicar();
    void visualizar();

    int getId();     
    String getTitulo();
    String getCategoria();
    Set<String> getEtiquetas();

    EstadoContenido getEstado();
    LocalDateTime getFechaCreacion();
    LocalDateTime getFechaPublicacion();

    String getTipo(); // "ARTICULO" | "VIDEO" | "IMAGEN"
}
