/*
Nombres: Esteban Sánchez y Javier Sánchez
Clase: Main que contiene el punto de entrada y la interacción con el usuario.

Nota: Se utilizó ChatGPT únicamente para consulta de dudas puntuales,
revisión de estructura del código y corrección de sintaxis.
*/

// Main.java
import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private final ControladorContenido controller;

    public Main() {
        this.controller = new ControladorContenido(new ContenidoService());
    }

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        System.out.println("=== CMS EGA ===");
        Usuario usuarioActivo = pedirUsuario(); // se puede reutilizar en la sesión

        int op;
        do {
            mostrarMenu();
            op = leerOpcion();
            switch (op) {
                case 1 -> controller.crearContenido(pedirDatosBasicos(), usuarioActivo);
                case 2 -> controller.listarFiltrado(pedirFiltros());
                case 3 -> controller.publicar(leerId(), usuarioActivo);
                case 4 -> controller.eliminar(leerId(), usuarioActivo);
                case 5 -> controller.reporteResumen();
                case 0 -> System.out.println("Adiós!");
                default -> System.out.println("Opción inválida");
            }
        } while (op != 0);
    }

    private void mostrarMenu() {
        System.out.println("""
            -------------------------
            1) Crear contenido
            2) Listar/Filtrar
            3) Publicar (ADMIN)
            4) Eliminar (ADMIN)
            5) Reporte
            0) Salir
            -------------------------""");
        System.out.print("Elige: ");
    }

    private int leerOpcion() {
        String s = sc.nextLine();
        try { return Integer.parseInt(s.trim()); }
        catch (Exception e) { return -1; }
    }

    private Map<String, String> pedirDatosBasicos() {
        Map<String, String> d = new HashMap<>();
        System.out.print("Tipo (ARTICULO|VIDEO|IMAGEN): ");
        d.put("tipo", sc.nextLine().trim());
        System.out.print("Título: ");
        d.put("titulo", sc.nextLine().trim());
        System.out.print("Categoría: ");
        d.put("categoria", sc.nextLine().trim());
        System.out.print("Etiquetas (csv): ");
        d.put("etiquetas", sc.nextLine().trim());

        // Campos específicos
        String tipo = d.get("tipo").toUpperCase();
        if (tipo.equals("ARTICULO")) {
            System.out.print("Cuerpo: ");
            d.put("cuerpo", sc.nextLine());
        } else if (tipo.equals("VIDEO")) {
            System.out.print("URL: ");
            d.put("url", sc.nextLine().trim());
            System.out.print("Duración (segundos): ");
            d.put("duracionSegundos", sc.nextLine().trim());
        } else if (tipo.equals("IMAGEN")) {
            System.out.print("URL: ");
            d.put("url", sc.nextLine().trim());
            System.out.print("Resolución (ej. 1920x1080): ");
            d.put("resolucion", sc.nextLine().trim());
        }

        return d;
    }

    private Map<String, String> pedirFiltros() {
        Map<String, String> f = new HashMap<>();
        System.out.print("Tipo (ENTER=Todos): ");
        f.put("tipo", sc.nextLine().trim());
        System.out.print("Categoría (ENTER=Todas): ");
        f.put("categoria", sc.nextLine().trim());
        System.out.print("Etiquetas (csv, ENTER=Ninguna): ");
        f.put("etiquetas", sc.nextLine().trim());
        return f;
    }

    private int leerId() {
        System.out.print("Id de contenido: ");
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (Exception e) { return -1; }
    }

    private Usuario pedirUsuario() {
        System.out.print("Tu nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Rol (ADMIN|EDITOR): ");
        String r = sc.nextLine().trim().toUpperCase();
        Rol rol = r.equals("ADMIN") ? Rol.ADMIN : Rol.EDITOR;
        return new Usuario(1, nombre, rol); // id fijo de sesión
    }
}
