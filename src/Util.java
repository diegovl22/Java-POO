
// Miembros estáticos y Constantes
// Declaramos una clase pública llamada 'Util'
public class Util {
    // 'public' -> indica que el metodopuede ser usuado desde cualquier otra clase.
    // 'static' -> significa que pertence a la clase, no a un objeto.
    // 'int' -> es el tipo de dato que el metodo devuelve (un número entero).
    // 'sumar' -> es el nombre del metodo.
    // '(int a, int b)' -> son los parámetros de entrada: dos números enteros que se van a sumar.
    public static int sumar(int a, int b) {
        // 'return' devuelve el resultado de la suma a quien llame al metodo.
        return a + b;

    }

    // 'public' -> la constante puede ser usada desde cualquier clase.
    // 'static' -> pertenece a la clase, no a un objeto
    // 'final' -> su valor no se puede cambiar (constante)
    // 'double' -> tipo de dato para numeros decimales.
    // 'PI' -> nombre de la constante, por la convencion se escribe en mayúsculas.
    // '3.1416' -> valor asignado a la constante PI.
    public static final double PI = 3.1416;
}
