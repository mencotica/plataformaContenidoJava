package platzi.play.plataforma;

import platzi.play.contenido.Genero;
import platzi.play.contenido.Pelicula;
import platzi.play.contenido.ResumenConetindo;
import platzi.play.excepcion.PeliculaExistenteException;
import platzi.play.util.ScanenerUtils;

import java.util.*;

public class Plataforma {

    private String nombre;
    private List <Pelicula> contenido;
    private Map <Pelicula, Integer> visualizaciones;

    public Plataforma(String nombre) {
        this.nombre = nombre;
        this.contenido = new ArrayList<>();
        this.visualizaciones = new HashMap<>();
    }

    public void agregar (Pelicula elemento) {
        Pelicula contenido = this.buscarPorTitulo(elemento.getTitulo());

        if (contenido != null){
            throw new PeliculaExistenteException(elemento.getTitulo());
        }

        this.contenido.add(elemento);
    }

    public void reproducir (Pelicula contenido) {
        int conteoActual = visualizaciones.getOrDefault(contenido, 0);
        System.out.println(contenido.getTitulo() + " ha sido reproducido " + conteoActual + " veces.");

        this.contarVisualizaciones(contenido);

        contenido.reproducir();
    }

    private void contarVisualizaciones (Pelicula contenido) {
        int conteoAtual = visualizaciones.getOrDefault(contenido, 0);

        visualizaciones.put(contenido, conteoAtual + 1);
    }

    public List<String> getTitulos () {
        return this.contenido.stream()
                .map(Pelicula::getTitulo)
                .toList();
    }

    public List<ResumenConetindo> getResumen () {
        return contenido.stream()
                .map(contenido -> new ResumenConetindo(contenido.getTitulo(), contenido.getDuracion(), contenido.getGenero()))
                .toList();
    }

    public Pelicula buscarPorTitulo (String titulo) {
        return this.contenido.stream()
                .filter(pelicula -> pelicula.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }

    public List<Pelicula> buscarPorGenero (Genero genero) {
        return this.contenido.stream()
                .filter(pelicula -> pelicula.getGenero().equals(genero))
                .toList();
    }

    public List<Pelicula> getPopulares (int cantidad) {
        return contenido.stream()
                .sorted(Comparator.comparingDouble(Pelicula::getCalificacion).reversed())
                .limit(cantidad)
                .toList();
    }

    public List<Pelicula> getPopularesFiltradas (double cantidadMin, double cantidadMax) {
        return contenido.stream()
                .filter(Pelicula -> Pelicula.getCalificacion() >= cantidadMin && Pelicula.getCalificacion() <= cantidadMax)
                .sorted(Comparator.comparingDouble(Pelicula::getCalificacion).reversed())
                .toList();
    }

    public int getDuracionTotal () {
        return contenido.stream()
                .mapToInt(Pelicula::getDuracion)
                .sum();
    }

    public List<Pelicula> getDuracionMaxMin (int opcion){
        int o;

        while (true) {
            if (opcion == 1 || opcion == 2) {
                o = opcion;
                break;
            } else {
                int opFallo = ScanenerUtils.capturarEntero("opcion no valida vuelve a intentar");
                opcion = opFallo;
            }
        }

        if (o == 1) {
            return contenido.stream()
                    .sorted(Comparator.comparingInt(Pelicula::getDuracion).reversed())
                    .limit(1)
                    .toList();
        }
        return contenido.stream()
                .sorted(Comparator.comparingInt(Pelicula::getDuracion))
                .limit(1)
                .toList();
    }

    public void eliminarPeli (Pelicula titulo) {
        this.contenido.remove(titulo);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Pelicula> getContenido() {
        return contenido;
    }

}
