package proyectoFinal;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca(); // Objeto biblioteca
        Admin admin = new Admin(999, "admin","1234"); // Objeto Admin

        Scanner sc = new Scanner(System.in);
        int opcion = -1; // "Todavia no han elegido salir, da igual que numero ingrese mientras no sea cero"

        do {
            try {

                System.out.println("\n=== BIBLIOTECA ===");
                System.out.println("1. Mostrar libros");
                System.out.println("2. Registrar usuario");
                System.out.println("3. Pedir libro");
                System.out.println("4. Devolver libro");
                System.out.println("5. Menu Admin");
                System.out.println("6. Reporte");
                System.out.println("0. Salir");

                System.out.print("Ingresa una opcion: ");
                opcion = sc.nextInt();

                switch (opcion) {

                    case 1:
                        biblioteca.mostrarLibros();
                        break;

                    case 2:
                        sc.nextLine(); // limpiar buffer
                        System.out.print("Nombre del usuario: ");
                        String nombre = sc.nextLine();
                        biblioteca.registrarUsuario(nombre);
                        break;

                    case 3:
                        System.out.print("ID Usuario: ");
                        int idU = sc.nextInt();

                        System.out.print("ID Libro: ");
                        int idL = sc.nextInt();

                        biblioteca.pedirLibro(idU, idL);
                        break;

                    case 4:
                        System.out.print("ID Usuario: ");
                        int idUsuario = sc.nextInt();

                        System.out.print("ID Libro: ");
                        int idLibro = sc.nextInt();

                        biblioteca.devolverLibro(idUsuario, idLibro);
                        break;

                    case 5:
                        sc.nextLine(); // limpiar buffer
                        System.out.print("Password admin: ");
                        String pass = sc.nextLine();

                        if (admin.login(pass)) {

                            int opAdmin = -1;

                            do {
                                try {
                                    System.out.println("\n=== MENU ADMIN ===");
                                    System.out.println("1. Registrar libro");
                                    System.out.println("2. Eliminar libro");
                                    System.out.println("3. Eliminar usuario");                          
                                    System.out.println("0. Volver");

                                    System.out.print("Opcion: ");
                                    opAdmin = sc.nextInt();

                                    switch (opAdmin) {

                                        case 1:
                                            sc.nextLine();
                                            System.out.print("Titulo: ");
                                            String t = sc.nextLine();

                                            System.out.print("Autor: ");
                                            String a = sc.nextLine();

                                            System.out.print("Fecha: ");
                                            int f = sc.nextInt();

                                            System.out.print("Stock: ");
                                            int s = sc.nextInt();

                                            biblioteca.registrarLibro(t, a, f, s);
                                            break;

                                        case 2:
                                            System.out.print("ID Libro: ");
                                            biblioteca.eliminarLibro(sc.nextInt());
                                            break;

                                        case 3:
                                            System.out.print("ID Usuario: ");
                                            biblioteca.eliminarUsuario(sc.nextInt());
                                            break;
                           
                                        case 0:
                                            System.out.println("Volviendo...");
                                            break;

                                        default:
                                            System.out.println("Opcion invalida.");
                                    }

                                } catch (InputMismatchException e) {
                                    System.out.println("ERROR: Debes ingresar numeros donde se pidan.");
                                    sc.nextLine(); // limpiar error
                                }

                            } while (opAdmin != 0);

                        } else {
                            System.out.println("Password incorrecto.");
                        }

                        break;

                    case 6:
                        biblioteca.reporte();
                        break;

                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opcion invalida.");

                }

            } catch (InputMismatchException e) {
                System.out.println("ERROR: Debes ingresar un numero.");
                sc.nextLine(); // limpiar buffer
            }

        } while (opcion != 0);

        sc.close();
    }
}