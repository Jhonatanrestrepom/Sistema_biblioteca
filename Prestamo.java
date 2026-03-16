import java.util.ArrayList;
import java.util.List;

public class Prestamo {

    private int idPrestamo;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private List<Libro> librosPrestados;

    public Prestamo(int idPrestamo, String fechaPrestamo) {
        this.idPrestamo = idPrestamo;
        this.fechaPrestamo = fechaPrestamo;
        librosPrestados = new ArrayList<>();
    }

    public void prestarLibro(Libro libro) {
        librosPrestados.add(libro);
    }

    public void devolverLibro(Libro libro) {
        librosPrestados.remove(libro);
    }
}