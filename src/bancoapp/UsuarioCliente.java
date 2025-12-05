package bancoapp;
public class UsuarioCliente extends Usuario {
    public UsuarioCliente(String nombreUsuario, String contraseña) {
        super(nombreUsuario, contraseña);
    }
    @Override
    public void mostrarPermisos() {
        System.out.println("Permisos: Depositar, Retirar, Ver movimientos, etc.");
    }
}
