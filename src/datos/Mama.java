
package datos;

import listaDoble.ListaDoblementeEnlazada;

public class Mama {
    /**
     * TODO: Implementar el método que devuelve las iniciales del nombre completo en mayúsculas.
     * Ejemplo: "maria lourdes armenta lindoro" -> "MLAL"
     *          "Juana Perez" -> "JP"
     *          "Ema" -> "E"
     * @return Iniciales en mayúsculas
     */
    // public String getIniciales() {
    //     // TODO: Implementar la lógica para obtener las iniciales
    // }

    private String id;
    private String nombre;
    private int edad;
    private Fecha fechaNacimiento;
    private ListaDoblementeEnlazada<Hijo> hijos;

    public Mama(String id, String nombre, int edad, Fecha fechaNacimiento) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
    }

    public Mama(String id, String nombre, int edad, Fecha fechaNacimiento, ListaDoblementeEnlazada<Hijo> hijos) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
        this.hijos = hijos;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public Fecha getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Fecha fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public ListaDoblementeEnlazada<Hijo> getHijos() { return hijos; }
    public void setHijos(ListaDoblementeEnlazada<Hijo> hijos) { this.hijos = hijos; }

    /**
     * TODO: Implementar el método esMenor para comparar el id de dos mamás.
     * Debe retornar true si el id de this es menor que el de la otra mamá.
     */
    // public boolean esMenor(Object q) {
    //     // TODO: Implementar comparación por id
    // }

    /**
     * TODO: Implementar el método esMayor para comparar el id de dos mamás.
     * Debe retornar true si el id de this es mayor que el de la otra mamá.
     */
    // public boolean esMayor(Object q) {
    //     // TODO: Implementar comparación por id
    // }

    /**
     * TODO: Implementar el método esIgual para comparar el id de dos mamás.
     * Debe retornar true si el id de this es igual al de la otra mamá.
     */
    // public boolean esIgual(Object q) {
    //     // TODO: Implementar comparación por id
    // }

    public String getIdNombreCompleto() { return id + "-" + nombre; }

    @Override
    public String toString() {
        try {
            int idNum = Integer.parseInt(id);
            return String.format("%03d", idNum);
        } catch (NumberFormatException e) {
            return id;
        }
    }
}


