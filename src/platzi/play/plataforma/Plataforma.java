package platzi.play.plataforma;

import platzi.play.contenido.ShortPeli;

import java.util.ArrayList;
import java.util.List;

public class Plataforma {

    private String nombre;
    private List <ShortPeli> contenido;

    public Plataforma(String nombre) {
        this.nombre = nombre;
        this.contenido = new ArrayList<>();
    }

    public void agregar (ShortPeli elemento) {
        this.contenido.add(elemento);
    }
    public List<String> getTitulos () {
        return this.contenido.stream()
                .map(ShortPeli::getTitulo)
                .toList();
    }

    public ShortPeli buscarPorTitulo (String titulo) {
        return this.contenido.stream()
                .filter(pelicula -> pelicula.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }

    public List<ShortPeli> buscarPorGenero (String genero) {
        return this.contenido.stream()
                .filter(pelicula -> pelicula.getGenero().equalsIgnoreCase(genero))
                .toList();
    }

    public void eliminarPeli (ShortPeli titulo) {
        this.contenido.remove(titulo);
    }

    public String getNombre() {
        return nombre;
    }

    public List<ShortPeli> getContenido() {
        return contenido;
    }

}
