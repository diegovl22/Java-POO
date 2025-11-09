
// Declaramos una clase llamada 'Perro'.
// La palabra 'extends' indica que 'Perro' hereda de la clase 'Animal'.
// Es decir, 'Perro' tendrá los metodos y atributos de 'Animal'.
public class Perro extends Animal {

    // La anotación @Override indica que este metodo sobreescribe (reemplaza)
    // un metodo con el mismo nombre definido en la clase padre 'Animal'.
    @Override
    void hacerSonido() {
        // Este metodo imprime un mensaje en la consola.
        // En este caso, personaliza el comportamiento del metodo heredado.
        // Para que el perro haga su propio sonido.
        System.out.println("Guau");
    }
}
