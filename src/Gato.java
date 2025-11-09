// Declaramos la clase 'Gato' que hereda (extends) de la clase 'Animal'.
// Gracias a la herencia, 'Gato' tiene acceso a los metodos y atributos de 'Animal'.
public class Gato extends Animal {

    // La anotación @Override indica que estamos sobreescribiendo (reescribiendo)
    // El metodo 'hacerSonido' heredado de la clase 'Animal'.
    @Override
    void hacerSonido()  {
        // En lugar de usar el sonido génerico del padre.
        // el gato define su propio comportamiento: imprimir "Miau"
        System.out.println("Miau");
    }
}
