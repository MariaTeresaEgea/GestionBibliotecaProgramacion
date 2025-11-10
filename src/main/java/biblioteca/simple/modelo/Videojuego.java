package biblioteca.simple.modelo;

import biblioteca.simple.contratos.Prestable;

public class Videojuego extends Producto implements Prestable {
    private String plataforma;
    private String genero;
    private boolean prestado;
    private Usuario usuarioActual;

    public Videojuego(String titulo, String anho, Formato formato, String plataforma, String genero) {
        super(titulo, anho, formato);
        this.plataforma = plataforma;
        this.genero = genero;
        this.prestado = false;
    }

    @Override
    public void prestar(Usuario u) {
        if (!prestado) {
            prestado = true;
            usuarioActual = u;
            System.out.println("🎮 " + getTitulo() + " prestado a " + u.getNombre());
        } else {
            System.out.println("⚠️ El videojuego ya está prestado.");
        }
    }

    @Override
    public void devolver() {
        if (prestado) {
            prestado = false;
            System.out.println("🔁 " + getTitulo() + " devuelto por " + usuarioActual.getNombre());
            usuarioActual = null;
        } else {
            System.out.println("⚠️ El videojuego no estaba prestado.");
        }
    }

    @Override
    public boolean estaPrestado() {
        return prestado;
    }

    public double horasEstimadas(double tamanioGB) {
        return tamanioGB * 10; // fórmula opcional
    }

    @Override
    public String toString() {
        return "Videojuego{" +
                "titulo='" + getTitulo() + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", genero='" + genero + '\'' +
                ", año='" + getAnho() + '\'' +
                ", formato=" + getFormato() +
                ", prestado=" + prestado +
                '}';
    }
}
