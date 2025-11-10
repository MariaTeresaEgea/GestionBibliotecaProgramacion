package biblioteca.simple.app;

import biblioteca.simple.modelo.*;
import biblioteca.simple.servicios.Catalogo;
import biblioteca.simple.contratos.Prestable;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.*;

public class main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Catalogo catalogo = new Catalogo();
    private static final List<Usuario> usuarios = new ArrayList<>();

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n===== MENÚ BIBLIOTECA =====");
            System.out.println("1. Añadir libro");
            System.out.println("2. Añadir película");
            System.out.println("3. Añadir videojuego");
            System.out.println("4. Listar materiales");
            System.out.println("5. Crear usuario");
            System.out.println("6. Prestar material");
            System.out.println("7. Devolver material");
            System.out.println("8. Exportar usuarios a JSON");
            System.out.println("9. Importar usuarios desde JSON");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> altaLibro();
                case 2 -> altaPelicula();
                case 3 -> altaVideojuego();
                case 4 -> listar();
                case 5 -> crearUsuario();
                case 6 -> prestar();
                case 7 -> devolver();
                case 8 -> exportarJSON();
                case 9 -> importarJSON();
            }
        } while (opcion != 0);
    }

    // Métodos auxiliares
    private static void altaLibro() {
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Año: ");
        String anho = sc.nextLine();
        System.out.print("Formato (DVD/BLU_RAY/DIGITAL/FISICO): ");
        Formato formato = Formato.valueOf(sc.nextLine().toUpperCase());
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("Páginas: ");
        int paginas = Integer.parseInt(sc.nextLine());

        catalogo.alta(new Libro(titulo, anho, formato, autor, paginas));
        System.out.println("✅ Libro añadido correctamente.");
    }

    private static void altaPelicula() {
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Año: ");
        String anho = sc.nextLine();
        System.out.print("Formato (DVD/BLU_RAY/DIGITAL/FISICO): ");
        Formato formato = Formato.valueOf(sc.nextLine().toUpperCase());
        System.out.print("Director: ");
        String director = sc.nextLine();
        System.out.print("Duración (minutos): ");
        int duracion = Integer.parseInt(sc.nextLine());

        catalogo.alta(new Pelicula(titulo, anho, formato, director, duracion));
        System.out.println("✅ Película añadida correctamente.");
    }

    private static void altaVideojuego() {
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Año: ");
        String anho = sc.nextLine();
        System.out.print("Formato (DVD/BLU_RAY/DIGITAL/FISICO): ");
        Formato formato = Formato.valueOf(sc.nextLine().toUpperCase());
        System.out.print("Plataforma: ");
        String plataforma = sc.nextLine();
        System.out.print("Género: ");
        String genero = sc.nextLine();

        catalogo.alta(new Videojuego(titulo, anho, formato, plataforma, genero));
        System.out.println("✅ Videojuego añadido correctamente.");
    }

    private static void listar() {
        List<Producto> lista = catalogo.listar();
        if (lista.isEmpty()) System.out.println("No hay materiales.");
        else lista.forEach(System.out::println);
    }

    private static void crearUsuario() {
        System.out.print("Nombre de usuario: ");
        String nombre = sc.nextLine();
        usuarios.add(new Usuario(nombre));
        System.out.println("✅ Usuario creado correctamente.");
    }

    private static Usuario buscarUsuario(String nombre) {
        for (Usuario u : usuarios)
            if (u.getNombre().equalsIgnoreCase(nombre)) return u;
        return null;
    }

    private static void prestar() {
        System.out.print("Título del material: ");
        String titulo = sc.nextLine();
        Producto p = catalogo.buscar(titulo).stream().findFirst().orElse(null);
        if (p instanceof Prestable prestable) {
            System.out.print("Nombre del usuario: ");
            String nombre = sc.nextLine();
            Usuario u = buscarUsuario(nombre);
            if (u == null) {
                System.out.println("Usuario no encontrado. ¿Desea crearlo? (s/n)");
                if (sc.nextLine().equalsIgnoreCase("s")) {
                    u = new Usuario(nombre);
                    usuarios.add(u);
                } else return;
            }
            prestable.prestar(u);
        } else {
            System.out.println("❌ Material no encontrado o no prestable.");
        }
    }

    private static void devolver() {
        System.out.print("Título del material: ");
        String titulo = sc.nextLine();
        Producto p = catalogo.buscar(titulo).stream().findFirst().orElse(null);
        if (p instanceof Prestable prestable) {
            prestable.devolver();
        } else {
            System.out.println("❌ Material no encontrado o no prestable.");
        }
    }

    private static void exportarJSON() {
        try (FileWriter writer = new FileWriter("usuarios.json")) {
            new Gson().toJson(usuarios, writer);
            System.out.println("✅ Usuarios exportados correctamente.");
        } catch (Exception e) {
            System.out.println("❌ Error exportando usuarios: " + e.getMessage());
        }
    }

    private static void importarJSON() {
        try (FileReader reader = new FileReader("usuarios.json")) {
            Type tipoLista = new TypeToken<ArrayList<Usuario>>() {}.getType();
            List<Usuario> importados = new Gson().fromJson(reader, tipoLista);
            usuarios.clear();
            usuarios.addAll(importados);
            System.out.println("✅ Usuarios importados correctamente (" + usuarios.size() + ").");
        } catch (Exception e) {
            System.out.println("❌ Error importando usuarios: " + e.getMessage());
        }
    }
}