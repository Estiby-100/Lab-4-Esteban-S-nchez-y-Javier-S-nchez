/*
Nombres: Esteban Sánchez y Javier Sánchez
Clase: Usuario que representa a un usuario del sistema con un rol específico (ADMIN o EDITOR).
Laboratorio 4 - Polimorfismo

Nota: Se utilizó ChatGPT únicamente para consulta de dudas puntuales,
revisión de estructura del código y corrección de sintaxis.
*/

// Usuario.java
public class Usuario {
    private final int id;
    private final String nombre;
    private Rol rol;

    public Usuario(int id, String nombre, Rol rol) {
        this.id = id;
        this.nombre = nombre;
        this.rol = rol;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    @Override
    public String toString() {
        return nombre + " (" + rol + ")";
    }
}
