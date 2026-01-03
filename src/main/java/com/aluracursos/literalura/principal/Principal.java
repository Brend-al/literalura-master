package com.aluracursos.literalura.principal;

import com.aluracursos.literalura.model.*;
import com.aluracursos.literalura.repository.AutorRepository;
import com.aluracursos.literalura.repository.LibroRepository;
import com.aluracursos.literalura.service.ConsumoAPI;
import com.aluracursos.literalura.service.ConvierteDatos;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private Scanner lectura = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();
    private final String URL_BASE = "https://gutendex.com/books/";
    private LibroRepository libroRepo;
    private AutorRepository autorRepo;

    // Constructor Senior: Inyectamos los repositorios
    public Principal(LibroRepository libroRepo, AutorRepository autorRepo) {
        this.libroRepo = libroRepo;
        this.autorRepo = autorRepo;
    }

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    ***************************************************
                    1 - Buscar libro por título (Guardar en BD)
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    0 - Salir
                    ***************************************************
                    """;
            System.out.println(menu);
            try {
                opcion = Integer.parseInt(lectura.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción no válida. Por favor, ingresa un número.");
                continue;
            }

            switch (opcion) {
                case 1 -> buscarLibroWeb();
                case 2 -> mostrarLibrosRegistrados();
                case 3 -> mostrarAutoresRegistrados();
                case 4 -> listarAutoresVivos();
                case 5 -> buscarLibrosPorIdioma();
                case 0 -> System.out.println("Cerrando la aplicación...");
                default -> System.out.println("Opción inválida");
            }
        }
    }

    private DatosLibros getDatosLibros() {
        System.out.println("Escribe el nombre del libro que deseas buscar:");
        var nombreLibro = lectura.nextLine();
        var json = consumoAPI.obtenerDatos(URL_BASE + "?search=" + nombreLibro.replace(" ", "+"));
        Datos datos = conversor.obtenerDatos(json, Datos.class);

        return datos.resultados().stream()
                .filter(l -> l.titulo().toUpperCase().contains(nombreLibro.toUpperCase()))
                .findFirst()
                .orElse(null);
    }

    private void buscarLibroWeb() {
        DatosLibros datos = getDatosLibros();
        if (datos != null) {
            // Verificamos si el libro ya está en la BD para evitar duplicados
            // Opcional: podrías usar un findByTitulo en libroRepo

            // Tratamiento del Autor: Verificamos si ya existe en la BD
            DatosAutor datosAutor = datos.autor().get(0);
            Autor autor = autorRepo.findByNombreContainsIgnoreCase(datosAutor.nombre())
                    .orElseGet(() -> autorRepo.save(new Autor(datosAutor)));

            // Creamos el libro y le asignamos el autor
            Libro libro = new Libro(datos);
            libro.setAutor(autor);

            try {
                libroRepo.save(libro);
                System.out.println("\n--- LIBRO GUARDADO CON ÉXITO ---");
                System.out.println(libro);
            } catch (Exception e) {
                System.out.println("Error: El libro ya se encuentra registrado.");
            }
        } else {
            System.out.println("Libro no encontrado en la API.");
        }
    }

    private void mostrarLibrosRegistrados() {
        List<Libro> libros = libroRepo.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados en la base de datos.");
        } else {
            libros.forEach(System.out::println);
        }
    }

    private void mostrarAutoresRegistrados() {
        List<Autor> autores = autorRepo.findAll();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
        } else {
            autores.forEach(System.out::println);
        }
    }

    private void listarAutoresVivos() {
        System.out.println("Ingrese el año para consultar autores vivos:");
        try {
            var anio = Integer.parseInt(lectura.nextLine());
            List<Autor> autores = autorRepo.autoresVivosEnDeterminadoAnio(anio);
            if (autores.isEmpty()) {
                System.out.println("No se encontraron autores vivos en ese año.");
            } else {
                autores.forEach(System.out::println);
            }
        } catch (NumberFormatException e) {
            System.out.println("Año no válido.");
        }
    }

    private void buscarLibrosPorIdioma() {
        System.out.println("""
                Ingrese el idioma para buscar los libros:
                es - español
                en - inglés
                fr - francés
                pt - portugués
                """);
        var idioma = lectura.nextLine();
        List<Libro> libros = libroRepo.findByIdioma(idioma);

        if (libros.isEmpty()) {
            System.out.println("No se encontraron libros en ese idioma en la base de datos.");
        } else {
            System.out.println("--- LIBROS EN EL IDIOMA SELECCIONADO ---");
            libros.forEach(System.out::println);
        }
    }
}