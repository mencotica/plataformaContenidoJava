package platzi.play.plataforma;

import platzi.play.contenido.Genero;
import platzi.play.contenido.Pelicula;
import platzi.play.excepcion.PeliculaExistenteException;
import platzi.play.util.ScanenerUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Plataforma {

    private String nombre;
    private List <Pelicula> contenido;

    public Plataforma(String nombre) {
        this.nombre = nombre;
        this.contenido = new ArrayList<>();
    }

    public void agregar (Pelicula elemento) {
        Pelicula contenido = this.buscarPorTitulo(elemento.getTitulo());

        if (contenido != null){
            throw new PeliculaExistenteException(elemento.getTitulo());
        }

        this.contenido.add(elemento);
    }
    public List<String> getTitulos () {
        return this.contenido.stream()
                .map(Pelicula::getTitulo)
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
