package platzi.play;

import platzi.play.contenido.ShortPeli;
import platzi.play.plataforma.Plataforma;
import platzi.play.util.ScanenerUtils;

import java.util.List;

public class Main {
    public static final String NOMBRE_PLATAFORMA = "PLATZI PLAY";
    public static final String VERSION = "1.0.0";

    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma(NOMBRE_PLATAFORMA);
        cargarPeliculas(plataforma);

        System.out.println(NOMBRE_PLATAFORMA + " v" + VERSION);

        final int AGREGAR_CONTENIDO = 1;
        final int MOSTRAR_TODO = 2;
        final int BUSCAR_TITULO = 3;
        final int BUSCAR_GENERO = 4;
        final int ELIMINAR = 8;
        final int SALIR = 9;

        while (true) {
            int opcionElegida = ScanenerUtils.capturarEntero("""
                    1 agregar contenido
                    2 mostrar todo
                    3 buscar por titulo
                    4 buscar por genero
                    8 eliminar
                    9 salir
                    """);
            switch (opcionElegida) {
                case AGREGAR_CONTENIDO -> {
                    String nombre = ScanenerUtils.capturarTexto("Nombre del contenido");
                    String genero = ScanenerUtils.capturarTexto("a que genero pertenece");
                    int duracion = ScanenerUtils.capturarEntero("duracion del contenido");
                    double calificacion = ScanenerUtils.capturarDecimal("calificacion del contenido");

                    plataforma.agregar(new ShortPeli(nombre, duracion, genero, calificacion));
                }
                case MOSTRAR_TODO -> {
                    List<String> titulos = plataforma.getTitulos();
                    titulos .forEach(System.out::println);

                }

                case BUSCAR_TITULO -> {
                    String nombreBuscado = ScanenerUtils.capturarTexto("nombre del contenido que buscas que buscas");
                    ShortPeli pelicula = plataforma.buscarPorTitulo(nombreBuscado);

                    if (pelicula != null) {
                        System.out.println(pelicula.obtenerFichaTecnica());
                    } else {
                        System.out.println(nombreBuscado + "no existe dentro de la plataforma");
                    }
                }

                case BUSCAR_GENERO -> {
                    String generoBuscado = ScanenerUtils.capturarTexto("genero del contenido a buscar");
                    List<ShortPeli> contenidoPorGenero = plataforma.buscarPorGenero(generoBuscado);

                    System.out.println(contenidoPorGenero.size() + " encontrados para el genero " + generoBuscado);
                    contenidoPorGenero.forEach(contenido -> System.out.println(contenido.obtenerFichaTecnica() + "\n"));
                }

                case ELIMINAR -> {
                    String nombreAEliminar = ScanenerUtils.capturarTexto("nombre del contenido a eliminar");
                    ShortPeli contenidoParaEliminar = plataforma.buscarPorTitulo(nombreAEliminar);

                    if (contenidoParaEliminar != null) {
                        plataforma.eliminarPeli(contenidoParaEliminar);
                        System.out.println(nombreAEliminar + " eliminado");
                    } else {
                        System.out.println(nombreAEliminar + " no existe dentro de la plataforma");
                    }
                }

                case SALIR -> System.exit(0);

            }
        }

    }

    private static void cargarPeliculas(Plataforma plataforma) {
        // Accion
        plataforma.agregar(new ShortPeli("Gladiator", 155, "Accion", 4.5));
        plataforma.agregar(new ShortPeli("Mad Max: Fury Road", 120, "Accion", 4.4));
        plataforma.agregar(new ShortPeli("John Wick", 101, "Accion", 4.0));
        plataforma.agregar(new ShortPeli("Top Gun: Maverick", 130, "Accion", 4.3));
        plataforma.agregar(new ShortPeli("Operación Cóndor", 130, "Accion", 3.7));

        // Ciencia ficcion
        plataforma.agregar(new ShortPeli("Interstellar", 169, "Ciencia ficcion", 4.8));
        plataforma.agregar(new ShortPeli("Matrix", 136, "Ciencia ficcion", 4.7));
        plataforma.agregar(new ShortPeli("Inception", 148, "Ciencia ficcion", 4.7));
        plataforma.agregar(new ShortPeli("Avatar", 162, "Ciencia ficcion", 4.0));
        plataforma.agregar(new ShortPeli("Dune", 155, "Ciencia ficcion", 4.3));
        plataforma.agregar(new ShortPeli("El Último Código", 120, "Ciencia ficcion", 3.5));

        // Comedia
        plataforma.agregar(new ShortPeli("Superbad", 113, "Comedia", 3.8));
        plataforma.agregar(new ShortPeli("Ted", 106, "Comedia", 3.4));
        plataforma.agregar(new ShortPeli("¿Qué pasó ayer?", 100, "Comedia", 3.9));
        plataforma.agregar(new ShortPeli("Risas en la Oficina", 95, "Comedia", 3.2));

        // Terror
        plataforma.agregar(new ShortPeli("It", 135, "Terror", 3.9));
        plataforma.agregar(new ShortPeli("El Conjuro", 112, "Terror", 3.8));
        plataforma.agregar(new ShortPeli("Scream", 111, "Terror", 3.7));
        plataforma.agregar(new ShortPeli("El Resplandor", 146, "Terror", 4.5));
        plataforma.agregar(new ShortPeli("La Sombra del Faro", 110, "Terror", 3.3));

        // Drama
        plataforma.agregar(new ShortPeli("Titanic", 195, "Drama", 4.2));
        plataforma.agregar(new ShortPeli("Forrest Gump", 142, "Drama", 4.7));
        plataforma.agregar(new ShortPeli("El Padrino", 175, "Drama", 4.9));
        plataforma.agregar(new ShortPeli("Joker", 122, "Drama", 4.2));
        plataforma.agregar(new ShortPeli("Parasite", 132, "Drama", 4.6));

        // Animacion
        plataforma.agregar(new ShortPeli("Coco", 105, "Animacion", 4.6));
        plataforma.agregar(new ShortPeli("Up", 96, "Animacion", 4.4));
        plataforma.agregar(new ShortPeli("Shrek", 90, "Animacion", 4.0));
        plataforma.agregar(new ShortPeli("Toy Story", 81, "Animacion", 4.4));
        plataforma.agregar(new ShortPeli("Encanto", 102, "Animacion", 3.6));

        // Fantasia
        plataforma.agregar(new ShortPeli("El Señor de los Anillos", 178, "Fantasia", 4.8));
        plataforma.agregar(new ShortPeli("Harry Potter y la piedra filosofal", 152, "Fantasia", 4.0));
        plataforma.agregar(new ShortPeli("El laberinto del fauno", 118, "Fantasia", 4.3));

        // Romance
        plataforma.agregar(new ShortPeli("Diario de una pasión", 123, "Romance", 3.9));
        plataforma.agregar(new ShortPeli("La La Land", 128, "Romance", 4.0));
        plataforma.agregar(new ShortPeli("Corazones en Bogotá", 105, "Romance", 3.0));

        // Suspenso
        plataforma.agregar(new ShortPeli("Seven", 127, "Suspenso", 4.6));
        plataforma.agregar(new ShortPeli("Memento", 113, "Suspenso", 4.4));
        plataforma.agregar(new ShortPeli("Psicosis", 109, "Suspenso", 4.4));

        // Documental
        plataforma.agregar(new ShortPeli("Planeta Azul", 85, "Documental", 4.8));
        plataforma.agregar(new ShortPeli("Free Solo", 100, "Documental", 4.1));

        // Musical
        plataforma.agregar(new ShortPeli("Grease", 110, "Musical", 3.6));
        plataforma.agregar(new ShortPeli("Mamma Mia!", 108, "Musical", 3.3));
    }
}
