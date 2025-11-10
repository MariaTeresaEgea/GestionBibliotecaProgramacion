package biblioteca.simple.modelo;

import biblioteca.simple.contratos.Prestable;

public class Libro extends Producto implements Prestable {
    private String autor;
    private int paginas;
    private boolean prestado;
    private Usuario usuarioActual;

    public Libro(String titulo, String anho, Formato formato, String autor, int paginas) {
        super(titulo, anho, formato);
        this.autor = autor;
        this.paginas = paginas;
        this.prestado = false;
    }

    @Override
    public void prestar(Usuario u) {
        if (!prestado) {
            prestado = true;
            usuarioActual = u;
            System.out.println("📖 " + getTitulo() + " prestado a " + u.getNombre());
        } else {
            System.out.println("⚠️ El libro ya está prestado.");
        }
    }

    @Override
    public void devolver() {
        if (prestado) {
            prestado = false;
            System.out.println("🔁 " + getTitulo() + " devuelto por " + usuarioActual.getNombre());
            usuarioActual = null;
        } else {
            System.out.println("⚠️ El libro no estaba prestado.");
        }
    }

    @Override
    public boolean estaPrestado() {
        return prestado;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + getTitulo() + '\'' +
                ", autor='" + autor + '\'' +
                ", páginas=" + paginas +
                ", año='" + getAnho() + '\'' +
                ", formato=" + getFormato() +
                ", prestado=" + prestado +
                '}';
    }
}