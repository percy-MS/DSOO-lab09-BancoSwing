package bancoapp;
public class UsuarioEmpleado extends Usuario {
    public UsuarioEmpleado(String nombreUsuario, String contraseña) {
        super(nombreUsuario, contraseña);
    }
    @Override
    public void mostrarPermisos() {
        System.out.println("Permisos: Crear cuentas, Depositar/Retirar para clientes, Ver clientes.");
    }
}
