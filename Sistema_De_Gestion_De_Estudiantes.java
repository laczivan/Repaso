/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_biblioteca;

/**
 *
 * @author zunig
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Sistema_De_Gestion_De_Estudiantes {
    private ArrayList<String> nombres;
    private ArrayList<String> apellidos;
    private ArrayList<Integer> edades;
    private ArrayList<String> identificaciones;
    private ArrayList<String> carreras;
    private Scanner scanner;

    public Sistema_De_Gestion_De_Estudiantes() {
        nombres = new ArrayList<>();
        apellidos = new ArrayList<>();
        edades = new ArrayList<>();
        identificaciones = new ArrayList<>();
        carreras = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("Sistema de gestion de estudiantes");
            System.out.println("Opcion 1: Agregar estudiante");
            System.out.println("Opcion 2: Eliminar estudiante");
            System.out.println("Opcion 3: Buscar estudiante");
            System.out.println("Opcion 4: Listar estudiantes por carrera");
            System.out.println("Opcion 5: Calcular promedio de edad");
            System.out.println("Opcion 6: Actualizar información");
            System.out.println("Opcion 7: Salir");
          
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                
                switch (opcion) {
                    case 1:
                        System.out.println("Agregar estudiante");
                        System.out.print("Nombre del alumno: ");
                        String nombre = scanner.nextLine();
                        if (nombre.isEmpty()) {
                            System.out.println("Error el nombre del alumno no puede estar vacia");
                            break;
                        }

                        System.out.print("Apellido del alumno: ");
                        String apellido = scanner.nextLine();
                        if (apellido.isEmpty()) {
                            System.out.println("Error el apellido del alumno no puede estar vacia");
                            break;
                        }

                        System.out.print("Edad del alumno: ");
                        int edad = Integer.parseInt(scanner.nextLine());
                        if (edad<=0) {
                            System.out.println("Error la edad del alumno no peude ser negativa");
                            break;
                        }

                        System.out.print("Número de identificacion del alumno: ");
                        String id = scanner.nextLine();
                        if (id.isEmpty()) {
                            System.out.println("Error el número de identificación no puede estar vacio.");
                            break;
                        }

                        System.out.print("Carrera del alumno: ");
                        String carrera = scanner.nextLine();
                        if (carrera.isEmpty()) {
                            System.out.println("Error la carrera no puede estar vacia.");
                            break;
                        }
                        nombres.add(nombre);
                        apellidos.add(apellido);
                        edades.add(edad);
                        identificaciones.add(id);
                        carreras.add(carrera);
                        System.out.println("Estudiante agregado correctamente :)");
                        break;

                    case 2:
                        System.out.println("Eliminar estudiante");
                        System.out.print("Ingrese el numero de identificación: ");
                        String idEliminar = scanner.nextLine();

                        if (idEliminar.isEmpty()) {
                            System.out.println("Error, debe ingresar un numero de identificacion.");
                            break;
                        }

                        boolean encontradoEliminar = false;
                        for (int i = 0; i < identificaciones.size(); i++) {
                            if (identificaciones.get(i).equals(idEliminar)) {
                                nombres.remove(i);
                                apellidos.remove(i);
                                edades.remove(i);
                                identificaciones.remove(i);
                                carreras.remove(i);
                                System.out.println("Estudiante eliminado correctamente");
                                encontradoEliminar = true;
                                break;
                            }
                        }

                        if (!encontradoEliminar) {
                            System.out.println("No se encontro a ningun alumno con esa identificacion :(");
                        }
                        break;
                    case 3:
                        System.out.println("Buscar estudiante");
                        System.out.println("Opcion 1: Buscar por nombre");
                        System.out.println("Opcion 2: Buscar por numero de identificacion");                     

                        int opcionBuscar = Integer.parseInt(scanner.nextLine());
                        
                        if (opcionBuscar == 1) {
                            System.out.print("Ingrese el nombre del alumno: ");
                            String nombreBuscar = scanner.nextLine();
                            boolean encontradoBuscar = false;
                            for (int i = 0; i<nombres.size(); i++) {
                                if (nombres.get(i).equals(nombreBuscar)) {
                                    System.out.println("ID: " + identificaciones.get(i) +
                                            " Nombre: " + nombres.get(i) +
                                            " " + apellidos.get(i) +
                                            "  Edad: " + edades.get(i) +
                                            " Carrera: " + carreras.get(i));
                                    encontradoBuscar = true;
                                }
                            }
                            if (!encontradoBuscar) {
                                System.out.println("No se encontraron estudiantes con ese nombre");
                            }
                        } else if (opcionBuscar == 2) {
                            System.out.print("Ingrese el numero de identificacion: ");
                            String idBuscar = scanner.nextLine();
                            boolean encontradoBuscar = false;
                            for (int i = 0; i < identificaciones.size(); i++) {
                                if (identificaciones.get(i).equals(idBuscar)) {
                                    System.out.println("ID: " + identificaciones.get(i) +
                                            "  Nombre: " + nombres.get(i) + " " + apellidos.get(i) +
                                            "  Edad: " + edades.get(i) +
                                            "  Carrera: " + carreras.get(i));
                                    encontradoBuscar = true;
                                    break;
                                }
                            }
                            if (!encontradoBuscar) {
                                System.out.println("No se encontro ningún estudiante con ese numero de identificacion.");
                            }
                        } else {
                            System.out.println("Opcion no valida.");
                        }
                        break;

                    case 4:
                        System.out.println("Listar estudiantes por carrera");
                        System.out.print("Ingrese la carrera: ");
                        String carreraListar = scanner.nextLine();

                        boolean encontradoCarrera = false;
                        for (int i = 0; i<carreras.size(); i++) {
                            if (carreras.get(i).equals(carreraListar)) {
                                System.out.println("ID: " + identificaciones.get(i) +
                                        "  Nombre: " + nombres.get(i) + " " + apellidos.get(i) +
                                        "  Edad: " + edades.get(i) +
                                        "  Carrera: " + carreras.get(i));
                                encontradoCarrera = true;
                            }
                        }

                        if (!encontradoCarrera) {
                            System.out.println("No se encontraron estudiantes en la carrera: " + carreraListar);
                        }
                        break;

                    case 5:
                        System.out.println("Calcular promedio de edad de alumnos");
                        if (edades.isEmpty()) {
                            System.out.println("No hay estudiantes aun");
                        } else {
                            int sumaEdades = 0;
                            for (int edadEst:edades) {
                                sumaEdades += edadEst;
                            }
                            double promedio = (double) sumaEdades/edades.size();
                            System.out.printf("El promedio de edad es:" + promedio);
                        }
                        break;

                    case 6:
                        System.out.println("Actualizar informscion");
                        System.out.print("Ingrese el numero de identificacion del estudiante: ");
                        String idActualizar = scanner.nextLine();
                        int indice = -1;
                        for (int i = 0; i < identificaciones.size(); i++) {
                            if (identificaciones.get(i).equals(idActualizar)) {
                                indice = i;
                                break;
                            }
                        }

                        if (indice == -1) {
                            System.out.println("No se encontro a ningun estudiante con esa identificacion.");
                            break;
                        }

                        System.out.println("Estudiante encontrado: " + nombres.get(indice) + " " + apellidos.get(indice) +
                                "  Edad: " + edades.get(indice) +
                                "  Carrera: " + carreras.get(indice));
                        System.out.println("Opcion 1. Actualizar carrera");
                        System.out.println("Opcion 2. Actualizar edad");

                        int opcionActualizar = Integer.parseInt(scanner.nextLine());
                        
                        if (opcionActualizar == 1) {
                            System.out.print("Nueva carrera: ");
                            String nuevaCarrera = scanner.nextLine();
                            if (nuevaCarrera.isEmpty()) {
                                System.out.println("Error, la carrera no puede estar vacia.");
                                break;
                            }
                            carreras.set(indice, nuevaCarrera);
                            System.out.println("Carrera actualizada correctamente");
                        } else if (opcionActualizar == 2) {
                            System.out.print("Nueva edad: ");
                            int nuevaEdad = Integer.parseInt(scanner.nextLine());
                            if (nuevaEdad <= 0) {
                                System.out.println("Error, la edad no puede ser negativa");
                                break;
                            }
                            edades.set(indice, nuevaEdad);
                            System.out.println("Edad actualizada correctamente :)");
                        } else {
                            System.out.println("Opcion no valida");
                        }
                        break;

                    case 7:
                        System.out.println("Nos vemos pronto :)");
                        break;

                    default:
                        System.out.println("Opcion no valida, intente nuevamente");
                }
            } catch (NumberFormatException e) {
                System.out.println(e);
                opcion = 0;
            } catch (Exception e) {
                System.out.println(e);
                opcion = 0;
            }
        } while (opcion != 7);
    }

    public static void main(String[] args) {
        Sistema_De_Gestion_De_Estudiantes sistema = new Sistema_De_Gestion_De_Estudiantes();
        sistema.mostrarMenu();
    }
}
