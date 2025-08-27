/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_biblioteca;

/**
 *
 * @author zunig
 */
public class Libro {
    private String titulo;
    private String autor;
    private int Año_publicacion;
    private String genero;
    private int cantidad_disponible;

    public Libro(String titulo) {
        this.titulo = titulo;
    }

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public Libro(String titulo, String autor, int Año_publicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.Año_publicacion = Año_publicacion;
    }

    public Libro(String titulo, String autor, int Año_publicacion, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.Año_publicacion = Año_publicacion;
        this.genero = genero;
    }

    public Libro(String titulo, String autor, int Año_publicacion, String genero, int cantidad_disponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.Año_publicacion = Año_publicacion;
        this.genero = genero;
        this.cantidad_disponible = cantidad_disponible;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAño_publicacion() {
        return Año_publicacion;
    }

    public void setAño_publicacion(int Año_publicacion) {
        this.Año_publicacion = Año_publicacion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getCantidad_disponible() {
        return cantidad_disponible;
    }

    public void setCantidad_disponible(int cantidad_disponible) {
        this.cantidad_disponible = cantidad_disponible;
    }
    public void Incrementar_Cantidad_De_Libros(){//metodo para incrementar cantidad
        this.cantidad_disponible++;
    }
    public void Decrementar_Cantidad_De_Libros(){
        this.cantidad_disponible--;
    }

    @Override
    public String toString() {
        return "Libro{" + "titulo=" +
                titulo + ", autor=" +
                autor + ", A\u00f1o_publicacion=" +
                Año_publicacion + ", genero=" +
                genero + ", cantidad_disponible=" +
                cantidad_disponible + '}';
    }
    public boolean Libro_Disponible(){
        return cantidad_disponible>0;
    }
    
    
}
