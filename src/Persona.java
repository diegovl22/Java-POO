public class Persona {

    // ---- ATRIBUTOS -----
    // 'String nombre' -> guarda el nombre de la persona.
    // 'int edad' -> guarda la edad de la persona.
    // No tienen modificador 'private' aqui, pero se recomienda usarlo
    // para aplicar mejor la encapsulación

    String nombre;
    int edad;

    // ----- CONSTRUCTOR ------
    // EL cosntructor se llama igual que la clase ('Persona').
    // Se ejecuta automáticamente cuando se crea un objeto de tipo Persona.
    // Sirve para inicializar los atributos con valores al momento de crear el objeto.

    public Persona(String nombre, int edad) {
        // 'this.nombre' -> se refiere al atributo de la clase.
        // 'nombre' -> es el parámetro recibido.
        // Se usa 'this' para diferenciar entre ambos.
        this.nombre = nombre;
        this.edad = edad;
    }

    // ----- METODO -----
    // Metodo llamado 'Saludar' que no devuelve nada (void)
    // Muestra un saludo personalizado con el nombre de la persona.
    void saludar() {
        System.out.println("Hola, soy " + nombre);
    }
}
