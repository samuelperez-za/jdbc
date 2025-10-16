import java.util.Scanner;
import model.Usuario;
import repository.UsuarioRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuarioRepository usuarioRepository = new UsuarioRepository();
        int opcion;

        do {
            System.out.println("1. Ingresar usuario");
            System.out.println("2. Consultar usuario por nombre");
            System.out.println("3. Listar todos los usuarios");
            System.out.println("4. Actualizar usuario");
            System.out.println("5. Eliminar usuario");
            System.out.println("6. Salir");
            System.out.print("Seleccione: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese edad: ");
                    Long edad = scanner.nextLong();

                    Usuario usuario = new Usuario(nombre, edad);
                    usuarioRepository.insertarUsuario(usuario);
                    System.out.println(" Usuario ingresado");
                    break;

                case 2:
                    System.out.print("Ingrese el nombre del usuario: ");
                    String nombreConsulta = scanner.nextLine();
                    Usuario encontrado = usuarioRepository.buscarUsuarioPorNombre(nombreConsulta);
                    if (encontrado != null) {
                        System.out.println("Usuario encontrado:");
                        System.out.println("Id: " + encontrado.getId() +
                                " | Nombre: " + encontrado.getNombre() +
                                " | Edad: " + encontrado.getEdad());
                    } else {
                        System.out.println(" No hay usuarios con ese nombre.");
                    }
                    break;

                case 3:
                    System.out.println("\nLista de usuarios:");
                    for (Usuario u : usuarioRepository.listarUsuarios()) {
                        System.out.println("Id: " + u.getId() +
                                " | Nombre: " + u.getNombre() +
                                " | Edad: " + u.getEdad());
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el ID del usuario que quiere actualizar: ");
                    Long idActualizar = scanner.nextLong();
                    scanner.nextLine();

                    Usuario existente = usuarioRepository.buscarUsuarioPorId(idActualizar);
                    if (existente != null) {
                        System.out.print("Nuevo nombre (" + existente.getNombre() + "): ");
                        String nuevoNombre = scanner.nextLine();
                        System.out.print("Nueva edad (" + existente.getEdad() + "): ");
                        Long nuevaEdad = scanner.nextLong();

                        existente.setNombre(nuevoNombre);
                        existente.setEdad(nuevaEdad);
                        usuarioRepository.actualizarUsuario(existente);
                        System.out.println("actualizado correctamente.");
                    } else {
                        System.out.println(" No hay usuarios con ese ID.");
                    }
                    break;

                case 5:
                    System.out.print("Ingrese el ID del usuario que quiere eliminar: ");
                    Long idEliminar = scanner.nextLong();
                    usuarioRepository.eliminarUsuario(idEliminar);
                    System.out.println(" eliminado correctamente.");
                    break;

                case 6:
                    System.out.println(" salio ");
                    break;

                default:
                    System.out.println(" Opción inválida.");
            }
        } while (opcion != 6);

        scanner.close();
    }
}
