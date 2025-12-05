package bancoapp;

import java.util.Scanner;

public class MainConsola {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco(sc);

        inicializarDatos(banco);

        banco.agregarUsuario(new UsuarioAdministrador("admin", "adminpass"));
        banco.agregarUsuario(new UsuarioEmpleado("empleado01", "emppass01"));
        banco.agregarUsuario(new UsuarioCliente("cliente01", "clipass01"));

        boolean salirSistema = false;
        while (!salirSistema) {
            System.out.println("\n======= INICIO DE SESIÓN =======");
            System.out.print("Usuario: ");
            String nick = sc.nextLine();
            System.out.print("Contraseña: ");
            String pass = sc.nextLine();

            Usuario usuarioActual = banco.buscarUsuario(nick);
            if (usuarioActual != null && usuarioActual.login(nick, pass)) {
                usuarioActual.mostrarDatos();
                usuarioActual.mostrarPermisos();
                
                if (usuarioActual instanceof UsuarioAdministrador) {
                    banco.menuAdministrador(sc);
                } else if (usuarioActual instanceof UsuarioEmpleado) {
                    banco.menuEmpleado(sc);
                } else if (usuarioActual instanceof UsuarioCliente) {
                    banco.menuCliente(sc);
                }

            } else {
                System.out.println("Acceso denegado: usuario o contraseña incorrectos o cuenta inactiva.");
            }

            System.out.println("¿Desea salir totalmente del sistema? (SI/NO)");
            salirSistema = sc.nextLine().trim().equalsIgnoreCase("SI");
        }
        System.out.println("Sistema cerrado. ¡Hasta pronto!");
        sc.close();    
    }

    private static void inicializarDatos(Banco banco) {
        try {
            Empleado empleadoInicial = new Empleado(
                "12345678", "Carlos Ruiz", "-", "999888777", "carlos@banco.com",
                "EMP01", "Gerente"
            );
            Cliente clienteInicial = new Cliente(
                "87654321", "Ana Torres", "-", "987654321", "ana@correo.com", "CLI01"
            );
            banco.getEmpleados().add(empleadoInicial);
            banco.getClientes().add(clienteInicial);
            System.out.println("Datos iniciales cargados correctamente.");
        } catch (Throwable e) {
            System.out.println("No se pudieron cargar los datos iniciales.");
        }
    }
}

