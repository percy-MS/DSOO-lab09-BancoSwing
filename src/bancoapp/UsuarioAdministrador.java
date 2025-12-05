package bancoapp;
public class UsuarioAdministrador extends Usuario {
    public UsuarioAdministrador(String nombreUsuario, String contraseña) {
        super(nombreUsuario, contraseña);
    }
    @Override
    public void mostrarPermisos() {
        System.out.println("Permisos: Acceso total, gestión de usuarios, empleados y clientes.");
    }
}
