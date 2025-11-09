// Herencia y Polimorfismo
// Declaramos una clase pública llamada 'Animal'.
// Esta será la clase base o clase padre, de la cual heredarán otras clases
// como 'Perro' y 'Gato'
public class Animal {

    // Definimos un metodo llamado 'hacerSonido'.
    // No tiene modificador 'public', por lo que su acceso es por defecto (default)
    // es decir, solo puede ser usado dentro del mismo paquete.
    void hacerSonido() {
        // Este metodo imprime un sonido génerico
        // Las clases hijas (Perro, Gato) podrán sobreescribir este metodo
        // para personalizar el sonido que hacen
        System.out.println("Sonido génerico");
    }
}