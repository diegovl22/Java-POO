//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    // El metodo 'main' es el punto de entrada de cualquier aplicación Java.
    // 'String[ args' permite recibir argumentos desde la línea de comandos.
    public static void main(String[] args) {

        // ---- CLASE Y OBJETO ----
        // Se crea un objeto 'p' a partir de la clase 'Persona'
        // Se llama al constructor con los valores "Oscar" y 25.
        Persona p = new Persona("Oscar", 25);

        // Llamamos al metodo 'saludar' del objeto ´p´.
        // Este metodo imprime un mensaje en consola.
        p.saludar();


        // ---- ENCAPSULACIÓN ----
        // Creamos un objeto 'cuenta' de tipo 'CuentaBancaria'.
        // La encapsulación permite proteger el atributo 'saldo'
        // y acceder a el solo mediante metodos públicos.
        CuentaBancaria cuenta =  new CuentaBancaria();

        // Consultamos el usando el metodo 'getSaldo',
        // sin acceder directamente al atributo privado.
        System.out.println("Saldo: " + cuenta.getSaldo());

        // ---- POLIMORFISMO ----
        // Creamos objetos de tipo 'Animal' pero que realmente son 'Gato' y 'Perro'.
        // Esto demuestra el polimorfismo: un mismo tipo (Aninal) se comporta distinto
        // segun el objeto real que representa
        Animal a1 = new Gato();
        Animal a2 = new Perro();

        // Llamamos al metodo 'hacerSonido' en cada objeto.
        // Cada clase hija (Gato, Perro) tiene su propia implementación.
        a1.hacerSonido(); // Resultado: "Miau"
        a2.hacerSonido(); // Resultado: "Guau"

        // ----- ESTÁTICOS Y CONSTANTES -----
        // Usamos el metodo estátic 'sumar' de la clase 'Util' sin crear un objeto.
        // Los metodos estáticos se puede usar directamente desde la clase.
        System.out.println("Suma: " + Util.sumar(5, 7 ));

        // Imprimimos la constante 'PI' definida en la clase 'Util'.
        // Las constantes 'final' no pueden cambiar su valor.
        System.out.println("Valor de PI: " + Util.PI);
    }
}