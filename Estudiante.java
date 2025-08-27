/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_biblioteca;

/**
 *
 * @author zunig
 */
public class Estudiante {
     private String nombre;
    private String apellido;
    private int edad;
    private String numero_identificacion;
    private String carrera;

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public Estudiante(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public Estudiante(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    public Estudiante(String nombre, String apellido, int edad, String numero_identificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.numero_identificacion = numero_identificacion;
    }

    public Estudiante(String nombre, String apellido, int edad, String numero_identificacion, String carrera) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.numero_identificacion = numero_identificacion;
        this.carrera = carrera;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getNumero_identificacion() {
        return numero_identificacion;
    }

    public void setNumero_identificacion(String numero_identificacion) {
        this.numero_identificacion = numero_identificacion;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    @Override
    public String toString() {
        return "Estudiante{" + "nombre=" + nombre +
                ", apellido=" + apellido + ", edad=" +
                edad + ", numero_identificacion=" +
                numero_identificacion + ", carrera=" + carrera + '}';
    }    
}
