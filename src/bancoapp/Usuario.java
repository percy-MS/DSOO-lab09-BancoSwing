package bancoapp;
public class Usuario {
    protected String nombreUsuario;
    protected String contraseña;
    protected boolean activo;

    public Usuario(String nombreUsuario, String contraseña) {
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
        this.activo = true;
    }

    public boolean login(String nombreUsuario, String contraseña) {
        return activo && this.nombreUsuario.equals(nombreUsuario) && this.contraseña.equals(contraseña);
    }

    public void mostrarDatos() {
        System.out.println("Usuario: " + nombreUsuario + " (Estado: " + (activo ? "Activo" : "Inactivo") + ")");
    }

    public void mostrarPermisos() {
        System.out.println("Permisos por defecto.");
    }
}
