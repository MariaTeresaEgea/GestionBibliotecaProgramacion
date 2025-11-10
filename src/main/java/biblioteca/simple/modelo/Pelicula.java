package biblioteca.simple.modelo;

import biblioteca.simple.contratos.Prestable;

public class Pelicula extends Producto implements Prestable {
    private String director;
    private int duracionMinutos;

    private boolean prestado;
    private Usuario usuarioActual;

    public Pelicula(String titulo, String anho, Formato formato, String director, int duracionMinutos) {
        super(titulo, anho, formato);
        this.director = director;
        this.duracionMinutos = duracionMinutos;
        this.prestado = false;
    }

    @Override
    public void prestar(Usuario u) {
        if (!prestado) {
            prestado = true;
            usuarioActual = u;
            System.out.println("🎬 " + getTitulo() + " prestada a " + u.getNombre());
        } else {
            System.out.println("⚠️ La película ya está prestada.");
        }
    }

    @Override
    public void devolver() {
        if (prestado) {
            prestado = false;
            System.out.println("🔁 " + getTitulo() + " devuelta por " + usuarioActual.getNombre());
            usuarioActual = null;
        } else {
            System.out.println("⚠️ La película no estaba prestada.");
        }
    }

    @Override
    public boolean estaPrestado() {
        return prestado;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + getTitulo() + '\'' +
                ", director='" + director + '\'' +
                ", duración=" + duracionMinutos + " min" +
                ", año='" + getAnho() + '\'' +
                ", formato=" + getFormato() +
                ", prestado=" + prestado +
                '}';
    }
}