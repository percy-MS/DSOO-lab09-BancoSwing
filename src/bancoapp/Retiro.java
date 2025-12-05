package bancoapp;
import java.time.LocalDateTime;

public class Retiro extends Transaccion {

    public Retiro(Cuenta cuenta, float monto, Cliente cliente, Empleado empleado) {
        super("R-" + System.currentTimeMillis(), // ID único por tiempo
              LocalDateTime.now(),
              monto,
              empleado,
              cuenta,
              cliente);
    }

        @Override
    public void procesar() {
        if (cuenta.debitar(monto, this)) {
            System.out.println("Retiro exitoso."); // Esto saldrá en el Output de NetBeans (útil para debug)
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

}
