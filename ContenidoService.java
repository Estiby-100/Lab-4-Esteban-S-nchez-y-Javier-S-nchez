/*
Nombres: Esteban Sánchez y Javier Sánchez
Clase: ContenidoService que gestiona los contenidos en el sistema.

Nota: Se utilizó ChatGPT únicamente para consulta de dudas puntuales,
revisión de estructura del código y corrección de sintaxis.
*/

// ContenidoService.java
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class ContenidoService {
    private final List<IContenido> contenidos = new ArrayList<>();  // Almacena todos los contenidos
    private final AtomicInteger nextId = new AtomicInteger(1); // Generador de IDs únicos

    public int nextId() {
        return nextId.getAndIncrement(); // Retorna el siguiente ID único
    }

    public void agregarContenido(IContenido contenido) {
        contenidos.add(contenido); // Agrega un nuevo contenido a la lista
    }

    public IContenido obtenerPorId(int id) {
        return contenidos.stream()
                .filter(c -> c.getId() == id)  //Filtra los elementos  para quedarse solo con aquellos cuyo id coincide con el valor recibido como parámetro.
                .findFirst() //Busca el primer elemento que cumple la condición del filtro.
                .orElse(null); //Retorna el elemento encontrado o null si no se encontró ninguno.
    }

    public List<IContenido> listar() {
        return Collections.unmodifiableList(contenidos); // Retorna una lista inmodificable de todos los contenidos
    }

    public List<IContenido> buscarFiltrado(String tipo, String categoria, Set<String> etiquetas) {
        return contenidos.stream()
                .filter(c -> tipo == null || tipo.isBlank() || c.getTipo().equalsIgnoreCase(tipo)) // Filtra por tipo si se proporciona
                .filter(c -> categoria == null || categoria.isBlank() || c.getCategoria().equalsIgnoreCase(categoria)) // Filtra por categoría si se proporciona
                .filter(c -> etiquetas == null || etiquetas.isEmpty() || c.getEtiquetas().containsAll(etiquetas)) //    Filtra por etiquetas si se proporcionan
                .collect(Collectors.toList());
    }

    public void eliminar(int id) {
        contenidos.removeIf(c -> c.getId() == id); // Elimina el contenido con el ID especificado
    }

    public String generarReporte() {
        long total = contenidos.size();
        Map<String, Long> porTipo = contenidos.stream()
                .collect(Collectors.groupingBy(IContenido::getTipo, Collectors.counting())); // Agrupa por tipo y cuenta
        Map<EstadoContenido, Long> porEstado = contenidos.stream() 
                .collect(Collectors.groupingBy(IContenido::getEstado, Collectors.counting())); // Agrupa por estado y cuenta
        return "Total: " + total + "\nPor tipo: " + porTipo + "\nPor estado: " + porEstado;
    }
}

