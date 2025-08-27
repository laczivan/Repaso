package sistema_de_gestion_biblioteca;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author zunig
 */
public class Sistema_De_Gestion_Biblioteca {
    private ArrayList<Libro> libros;
    private Scanner scanner;

    public Sistema_De_Gestion_Biblioteca() {
        libros = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("Sistema de gestion de biblioteca");
            System.out.println("Opcion 1: Agregar libro");
            System.out.println("Opcion 2: Eliminar libro");
            System.out.println("Opcion 3: Buscar libro");
            System.out.println("Opcion 4: Listar todos los libros");
            System.out.println("Opcion 5: Prestar libro");
            System.out.println("Opcion 6: Devolver libro");
            System.out.println("Opcion 7: Salir");
         
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                
                switch (opcion) {
                    case 1:
                        System.out.print("Titulo: ");
                        String titulo = scanner.nextLine();
                        if (titulo.isEmpty()) {
                            System.out.println("Error el titulo del libro " +
                                    "no puede estar vacio");
                            break;
                        }

                        System.out.print("Autor: ");
                        String autor = scanner.nextLine();
                        if (autor.isEmpty()) {
                            System.out.println("Error el nombre el autor"+
                                    " no puede estar vacio");
                            break;
                        }

                        System.out.print("Año de publicación: ");
                        int año = Integer.parseInt(scanner.nextLine());
                        if (año<0 || año>2025) {
                            System.out.println("Error el Aaño no es valido.");
                            break;
                        }

                        System.out.print("Genero: ");
                        String genero = scanner.nextLine();
                        if (genero.isEmpty()) {
                            System.out.println("Error el genero del libro " +
                                    "no puede estar avcio");
                            break;
                        }

                        System.out.print("Cantidad disponible: ");
                        int cantidad = Integer.parseInt(scanner.nextLine());
                        if (cantidad < 0) {
                            System.out.println("No hay libros negativos genio xd");
                            break;
                        }

                        Libro nuevoLibro = new Libro(titulo, autor, año, genero, cantidad);
                        libros.add(nuevoLibro);
                        System.out.println("Se agrego el libro correctamente");
                        break;

                    case 2:
                        System.out.println("Eliminar libro");
                        System.out.print("Ingrese el título del libro a eliminar: ");
                        String tituloEliminar = scanner.nextLine().trim();

                        if (tituloEliminar.isEmpty()) {
                            System.out.println("Error ingresa un titulo valido");
                            break;
                        }
                        boolean encontradoEliminar = false;
                        for (int i = 0; i < libros.size(); i++) {
                            if (libros.get(i).getTitulo().equalsIgnoreCase(tituloEliminar)) {
                                libros.remove(i);
                                System.out.println("El libro se ha eliminado correctamente :)");
                                encontradoEliminar = true;
                                break;
                            }
                        }

                        if (!encontradoEliminar) {
                            System.out.println("No se ha encontro ningún libro con ese titulo");
                        }
                        break;

                    case 3:
                        System.out.println("Buscar libro");
                        System.out.println("Opcion 1: Buscar por titulo");
                        System.out.println("Opcion 2: Buscar por autor");
           
                        int opcionBuscar = Integer.parseInt(scanner.nextLine());
                        
                        if (opcionBuscar == 1) {
                            System.out.print("Ingrese el titulo del libro: ");
                            String tituloBuscar = scanner.nextLine();
                            boolean encontradoBuscar = false;
                            for (Libro libro : libros) {
                                if (libro.getTitulo().equalsIgnoreCase(tituloBuscar)) {
                                    System.out.println(libro);
                                    encontradoBuscar = true;
                                }
                            }
                            if (!encontradoBuscar) {
                                System.out.println("No se encontro ningun libro con ese nombre :(");
                            }
                        } else if (opcionBuscar == 2) {
                            System.out.print("Ingrese el nombre del autor: ");
                            String autorBuscar = scanner.nextLine();
                            boolean encontradoBuscar = false;
                            for (Libro libro : libros) {
                                if (libro.getAutor().equalsIgnoreCase(autorBuscar)) {
                                    System.out.println(libro);
                                    encontradoBuscar = true;
                                }
                            }
                            if (!encontradoBuscar) {
                                System.out.println("No se han encontrado libros de ese autor");
                            }
                        } else {
                            System.out.println("Opción no valida :(");
                        }
                        break;

                    case 4:
                        System.out.println("Libros:");
                        if (libros.isEmpty()) {
                            System.out.println("No hay libros de momento");
                        } else {
                            for (int i = 0; i<libros.size(); i++) {
                                System.out.println((i+ 1) + " " + libros.get(i));
                            }
                        }
                        break;

                    case 5:
                        System.out.println("Prestar Libro");
                        System.out.print("Ingresa el título del libro para ver si te lo presto :) ");
                        String tituloPrestar = scanner.nextLine();

                        boolean encontradoPrestar = false;
                        for (Libro libro : libros) {
                            if (libro.getTitulo().equalsIgnoreCase(tituloPrestar)) {
                                encontradoPrestar = true;
                                if (libro.getCantidad_disponible()>0) {
                                    libro.setCantidad_disponible(libro.getCantidad_disponible()-1);
                                    System.out.println("Ok, te lo presto, me quedan: " +
                                            libro.getCantidad_disponible() + " disponibles");
                                } else {
                                    System.out.println("No tengo libro disponible para prestarte :(");
                                }
                                break;
                            }
                        }

                        if (!encontradoPrestar) {
                            System.out.println("No se ha encontrado ningun libro con ese titulo");
                        }
                        break;

                    case 6:
                        System.out.println("Devolver libro");
                        System.out.print("Ingrese el título del libro que va a devolver: ");
                        String tituloDevolver = scanner.nextLine();

                        boolean encontradoDevolver = false;
                        for (Libro libro : libros) {
                            if (libro.getTitulo().equalsIgnoreCase(tituloDevolver)) {
                                encontradoDevolver = true;
                                libro.setCantidad_disponible(libro.getCantidad_disponible()+1);
                                System.out.println("Libro devuelto correctamente, vuelva pronto :)");
                                break;
                            }
                        }

                        if (!encontradoDevolver) {
                            System.out.println("No se ha encontrado ningun libro con ese titulo");
                        }
                        break;

                    case 7:
                        System.out.println("Vuelva pronto :)");
                        break;

                    default:
                        System.out.println("Opcion no valida, intente otra vez");
                }
            } catch (NumberFormatException e) {
                System.out.println(e);
                opcion = 0;
            }
        } while (opcion!=7);
    }

    public static void main(String[] args) {
        Sistema_De_Gestion_Biblioteca sistema = new Sistema_De_Gestion_Biblioteca();
        sistema.mostrarMenu();
    }
}