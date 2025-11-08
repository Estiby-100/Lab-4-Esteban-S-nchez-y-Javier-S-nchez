/*
Nombres: Esteban Sánchez y Javier Sánchez
Clase: ControladorContenido que maneja las operaciones sobre los contenidos.

Nota: Se utilizó ChatGPT únicamente para consulta de dudas puntuales,
revisión de estructura del código y corrección de sintaxis.
*/

// ControladorContenido.java
import java.util.*;

public class ControladorContenido {
    private final ContenidoService service;

    public ControladorContenido(ContenidoService service) {
        this.service = service;
    }

    public void crearContenido(Map<String, String> datos, Usuario usuario) {
        // Permisos: ADMIN y EDITOR pueden crear
        String tipo = datos.getOrDefault("tipo", "").toUpperCase(); // ARTICULO | VIDEO | IMAGEN
        String titulo = datos.getOrDefault("titulo", ""); 
        String categoria = datos.getOrDefault("categoria", ""); 
        Set<String> etiquetas = parseEtiquetas(datos.getOrDefault("etiquetas", ""));
        int id = service.nextId();

        switch (tipo) {
            // Crear según el tipo usando los datos proporcionados
            case "ARTICULO" -> {
                String cuerpo = datos.getOrDefault("cuerpo", "(sin cuerpo)");
                Articulo a = new Articulo(id, titulo, categoria, etiquetas, usuario, cuerpo);
                service.agregarContenido(a);
                System.out.println("Creado " + a);
            }
            case "VIDEO" -> {
                String url = datos.getOrDefault("url", "");
                int dur = parseIntSafe(datos.get("duracionSegundos"), 0);
                Video v = new Video(id, titulo, categoria, etiquetas, usuario, url, dur);
                service.agregarContenido(v);
                System.out.println("Creado " + v);
            }
            case "IMAGEN" -> {
                String url = datos.getOrDefault("url", "");
                String res = datos.getOrDefault("resolucion", "1024x768");
                Imagen img = new Imagen(id, titulo, categoria, etiquetas, usuario, url, res);
                service.agregarContenido(img);
                System.out.println("Creada " + img);
            }
            default -> System.out.println("Tipo inválido. Usa ARTICULO | VIDEO | IMAGEN.");
        }
    }

    public List<IContenido> listarFiltrado(Map<String, String> filtros) { // aqui lo que se hace es obtener los filtros de cada campo
        String tipo = filtros.getOrDefault("tipo", null);
        String categoria = filtros.getOrDefault("categoria", null);
        Set<String> etiquetas = parseEtiquetas(filtros.getOrDefault("etiquetas", ""));
        List<IContenido> res = service.buscarFiltrado(tipo, categoria, etiquetas);
        res.forEach(System.out::println);
        return res;
    }

    public void publicar(int id, Usuario usuario) {
        if (usuario.getRol() != Rol.ADMIN) {
            System.out.println("Solo ADMIN puede publicar."); // verifica si el usuario tiene rol de ADMIN
            return;
        }
        IContenido c = service.obtenerPorId(id);
        if (c == null) {
            System.out.println("No existe contenido con id=" + id); // verifica si el contenido existe
            return;
        }
        c.publicar();
    }

    public void eliminar(int id, Usuario usuario) {
        if (usuario.getRol() != Rol.ADMIN) {
            System.out.println("Solo ADMIN puede eliminar."); // verifica si el usuario tiene rol de ADMIN
            return;
        }
        IContenido c = service.obtenerPorId(id);
        if (c == null) {
            System.out.println("No existe contenido con id=" + id);
            return;
        }
        service.eliminar(id);
        System.out.println("Eliminado id=" + id);
    }

    public String reporteResumen() {
        String r = service.generarReporte(); // genera el reporte llamando al servicio
        System.out.println(r);
        return r;
    }

    private Set<String> parseEtiquetas(String csv) {
        if (csv == null || csv.isBlank()) return new LinkedHashSet<>(); // Retorna conjunto vacío si no hay etiquetas
        String[] parts = csv.split(","); // Divide la cadena por comas
        Set<String> out = new LinkedHashSet<>(); // Usa LinkedHashSet para mantener el orden y evitar duplicados
        for (String p : parts) { // Itera sobre cada parte
            String s = p.trim(); // Elimina espacios en blanco
            if (!s.isEmpty()) out.add(s);
        }
        return out;
    }

    private int parseIntSafe(String s, int def) {
        try { return (s == null || s.isBlank()) ? def : Integer.parseInt(s); } // Intenta convertir la cadena a entero
        catch (Exception e) { return def; }
    }
}
