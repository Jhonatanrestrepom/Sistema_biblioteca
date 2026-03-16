import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Libro> listaLibros;
    private List<Usuario> listaUsuarios;

    public Biblioteca() {
        listaLibros = new ArrayList<>();
        listaUsuarios = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        listaLibros.add(libro);
    }

    public void registrarUsuario(Usuario usuario) {
        listaUsuarios.add(usuario);
    }

    public void prestarLibro(Usuario usuario, Libro libro) {
        if (libro.isDisponible()) {
            usuario.prestarLibro(libro);
            libro.actualizarEstado(false);
            System.out.println("Libro prestado");
        } else {
            System.out.println("Libro no disponible");
        }
    }

    public void devolverLibro(Usuario usuario, Libro libro) {
        usuario.devolverLibro(libro);
        libro.actualizarEstado(true);
        System.out.println("Libro devuelto");
    }
}