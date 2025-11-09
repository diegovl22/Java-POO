
// Declaramos la clase pública 'CuentaBancaria'
// Representa una cuenta de banco con operaciones básicas
public class CuentaBancaria {

    // ---- ENCAPSULACIÓN ----
    // Atributo privado que almacena el saldo de la cuenta.
    // 'private' significa que esto se puede acceder a esta variable
    // desde dentro de esta clase (nadie fuera puede modificarlo directamente)
    private double saldo;

    // ----- METODO PÚBLICO PARA MODIFICAR EL SALDO -----
    // Metodo que permite depositar dinero en la cuenta.
    // 'public' -> puede ser usado desde otras clases.
    // 'void' -> no devuelve ningun valor.
    // 'monto' -> es el parametro que indica cuánto dinero se va a depositar.
    public void depositar(double monto) {
        // Agragamos el monto al saldo actual.
        saldo += monto;
    }

    // ----- METODO PÚBLICO PARA CONSULTAR EL SALDO -----
    // Este metodo devuelve el valor actual del saldo.
    // Se le llmma "getter" porque obtiene el valor del atributo privado 'saldo'.
    public double getSaldo() {
        // Retornamos el valor de 'saldo' para que otras clases puedan leerlo
        // pero sin poder modificarlo directamente
        return saldo;
    }

}
