package platzi.play;

import platzi.play.contenido.Genero;
import platzi.play.contenido.Pelicula;
import platzi.play.contenido.ResumenConetindo;
import platzi.play.excepcion.PeliculaExistenteException;
import platzi.play.plataforma.Plataforma;
import platzi.play.util.ScanenerUtils;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static final String NOMBRE_PLATAFORMA = "PLATZI PLAY ";
    public static final String VERSION = "1.0.0";

    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma(NOMBRE_PLATAFORMA);
        cargarPeliculas(plataforma);

        System.out.println(NOMBRE_PLATAFORMA + " v" + VERSION);

        final int AGREGAR_CONTENIDO = 1;
        final int MOSTRAR_TODO = 2;
        final int BUSCAR_TITULO = 3;
        final int BUSCAR_GENERO = 4;
        final int VER_POPULARES = 5;
        final int VER_POPULARES_FILTRADAS = 6;
        final int REPRODUCIR = 7;
        final int VER_LARGA_PEQUENA = 8;
        final int ELIMINAR = 9;
        final int SALIR = 10;


        System.out.println("Mas de " + plataforma.getDuracionTotal() + " minutos de contenido! \n");

        while (true) {
            int opcionElegida = ScanenerUtils.capturarEntero("""
                    1 agregar contenido
                    2 mostrar todo
                    3 buscar por titulo
                    4 buscar por genero
                    5 ver populares
                    6 ver populares filtradas
                    7 reproducir
                    8 ver la mas larga o la mas pequeña
                    9 eliminar
                    10 salir
                    """);
            switch (opcionElegida) {

                case AGREGAR_CONTENIDO -> {
                    String nombre = ScanenerUtils.capturarTexto("Nombre del contenido");
                    Genero genero = ScanenerUtils.capturarGenero("genero del contenido");
                    int duracion = ScanenerUtils.capturarEntero("duracion del contenido");
                    double calificacion = ScanenerUtils.capturarDecimal("calificacion del contenido");

                    try {
                        plataforma.agregar(new Pelicula(nombre, duracion, genero, calificacion));
                    } catch (PeliculaExistenteException e) {
                        System.out.println(e.getMessage());
                    }
                }

                case MOSTRAR_TODO -> {
                    List<ResumenConetindo> contenidosResumidos = plataforma.getResumen();
                    contenidosResumidos.forEach(contenido -> System.out.println(contenido.toString() + "\n"));

                }

                case BUSCAR_TITULO -> {
                    String nombreBuscado = ScanenerUtils.capturarTexto("nombre del contenido que buscas que buscas");
                    Pelicula pelicula = plataforma.buscarPorTitulo(nombreBuscado);

                    if (pelicula != null) {
                        System.out.println(pelicula.obtenerFichaTecnica());
                    } else {
                        System.out.println(nombreBuscado + "no existe dentro de la plataforma");
                    }
                }

                case BUSCAR_GENERO -> {
                    Genero generoBuscado = ScanenerUtils.capturarGenero("genero del contenido a buscar");
                    List<Pelicula> contenidoPorGenero = plataforma.buscarPorGenero(generoBuscado);

                    System.out.println(contenidoPorGenero.size() + " encontrados para el genero " + generoBuscado);
                    contenidoPorGenero.forEach(contenido -> System.out.println(contenido.obtenerFichaTecnica() + "\n"));
                }

                case VER_POPULARES -> {
                    int cantidad = ScanenerUtils.capturarEntero("cantidad de resultados a mostrar");

                    List<Pelicula> contenidosPopulares = plataforma.getPopulares(cantidad);
                    contenidosPopulares.forEach(contenido -> System.out.println(contenido.obtenerFichaTecnica() + "\n"));
                }

                case VER_POPULARES_FILTRADAS -> {
                    double cantidadMax = ScanenerUtils.capturarDecimal("cual es el maximo de popularidad que buscas");
                    double cantidadMin = ScanenerUtils.capturarDecimal("cual es el minimo de popularidad buscado");

                    List<Pelicula> contenidoPopularFiltrado = plataforma.getPopularesFiltradas(cantidadMin, cantidadMax);
                    contenidoPopularFiltrado.forEach(contenido -> System.out.println(contenido.obtenerFichaTecnica() + "\n"));
                }

                case REPRODUCIR -> {
                    String nombre = ScanenerUtils.capturarTexto("Nombre del conetnido a reproducir");
                    Pelicula contenido = plataforma.buscarPorTitulo(nombre);

                    if (contenido != null) {
                        plataforma.reproducir(contenido);
                    } else {
                        System.out.println(nombre + " no existe");
                    }

                }

                case VER_LARGA_PEQUENA -> {
                    System.out.println("""
                1) pelicula mas larga
                2) pelicula mas corta""");
                    int opcion = ScanenerUtils.capturarEntero("selecciona la opcion: ");

                    List<Pelicula> peliculaMasMin = plataforma.getDuracionMaxMin(opcion);
                    peliculaMasMin.forEach(contenido -> System.out.println(contenido.obtenerFichaTecnica()));
                }

                case ELIMINAR -> {
                    String nombreAEliminar = ScanenerUtils.capturarTexto("nombre del contenido a eliminar");
                    Pelicula contenidoParaEliminar = plataforma.buscarPorTitulo(nombreAEliminar);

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
        plataforma.agregar(new Pelicula("Gladiator", 155, Genero.ACCION, 4.5));
        plataforma.agregar(new Pelicula("Mad Max: Fury Road", 120, Genero.ACCION, 4.4));
        plataforma.agregar(new Pelicula("John Wick", 101, Genero.ACCION, 4.0));
        plataforma.agregar(new Pelicula("Top Gun: Maverick", 130, Genero.ACCION, 4.3));
        plataforma.agregar(new Pelicula("Operación Cóndor", 130, Genero.ACCION, 3.7));

        // Ciencia ficcion
        plataforma.agregar(new Pelicula("Interstellar", 169, Genero.CIENCIA_FICCION, 4.8));
        plataforma.agregar(new Pelicula("Matrix", 136, Genero.CIENCIA_FICCION, 4.7));
        plataforma.agregar(new Pelicula("Inception", 148, Genero.CIENCIA_FICCION, 4.7));
        plataforma.agregar(new Pelicula("Avatar", 162, Genero.CIENCIA_FICCION, 4.0));
        plataforma.agregar(new Pelicula("Dune", 155, Genero.CIENCIA_FICCION, 4.3));
        plataforma.agregar(new Pelicula("El Último Código", 120, Genero.CIENCIA_FICCION, 3.5));

        // Comedia
        plataforma.agregar(new Pelicula("Superbad", 113, Genero.COMEDIA, 3.8));
        plataforma.agregar(new Pelicula("Ted", 106, Genero.COMEDIA, 3.4));
        plataforma.agregar(new Pelicula("¿Qué pasó ayer?", 100, Genero.COMEDIA, 3.9));
        plataforma.agregar(new Pelicula("Risas en la Oficina", 95, Genero.COMEDIA, 3.2));

        // Terror
        plataforma.agregar(new Pelicula("It", 135, Genero.TERROR, 3.9));
        plataforma.agregar(new Pelicula("El Conjuro", 112, Genero.TERROR, 3.8));
        plataforma.agregar(new Pelicula("Scream", 111, Genero.TERROR, 3.7));
        plataforma.agregar(new Pelicula("El Resplandor", 146, Genero.TERROR, 4.5));
        plataforma.agregar(new Pelicula("La Sombra del Faro", 110, Genero.TERROR, 3.3));

        // Drama
        plataforma.agregar(new Pelicula("Titanic", 195, Genero.DRAMA, 4.2));
        plataforma.agregar(new Pelicula("Forrest Gump", 142, Genero.DRAMA, 4.7));
        plataforma.agregar(new Pelicula("El Padrino", 175, Genero.DRAMA, 4.9));
        plataforma.agregar(new Pelicula("Joker", 122, Genero.DRAMA, 4.2));
        plataforma.agregar(new Pelicula("Parasite", 132, Genero.DRAMA, 4.6));

        // Animacion
        plataforma.agregar(new Pelicula("Coco", 105, Genero.ANIMADA, 4.6));
        plataforma.agregar(new Pelicula("Up", 96, Genero.ANIMADA, 4.4));
        plataforma.agregar(new Pelicula("Shrek", 90, Genero.ANIMADA, 4.0));
        plataforma.agregar(new Pelicula("Toy Story", 81, Genero.ANIMADA, 4.4));
        plataforma.agregar(new Pelicula("Encanto", 102, Genero.ANIMADA, 3.6));

        // Fantasia
        plataforma.agregar(new Pelicula("El Señor de los Anillos", 178, Genero.FANTASIA, 4.8));
        plataforma.agregar(new Pelicula("Harry Potter y la piedra filosofal", 152, Genero.FANTASIA, 4.0));
        plataforma.agregar(new Pelicula("El laberinto del fauno", 118, Genero.FANTASIA, 4.3));

        // Romance
        plataforma.agregar(new Pelicula("Diario de una pasión", 123, Genero.ROMANCE, 3.9));
        plataforma.agregar(new Pelicula("La La Land", 128, Genero.ROMANCE, 4.0));
        plataforma.agregar(new Pelicula("Corazones en Bogotá", 105, Genero.ROMANCE, 3.0));

        // Suspenso
        plataforma.agregar(new Pelicula("Seven", 127, Genero.SUSPENSO, 4.6));
        plataforma.agregar(new Pelicula("Memento", 113, Genero.SUSPENSO, 4.4));
        plataforma.agregar(new Pelicula("Psicosis", 109, Genero.SUSPENSO, 4.4));

        // Documental
        plataforma.agregar(new Pelicula("Planeta Azul", 85, Genero.DOCUMENTAL, 4.8));
        plataforma.agregar(new Pelicula("Free Solo", 100, Genero.DOCUMENTAL, 4.1));

        // Musical
        plataforma.agregar(new Pelicula("Grease", 110, Genero.MUSICAL, 3.6));
        plataforma.agregar(new Pelicula("Mamma Mia!", 108, Genero.MUSICAL, 3.3));
    }
}
