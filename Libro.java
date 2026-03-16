public class Libro {

    private String titulo;
    private String autor;
    private String genero;
    private boolean estadoDisponibilidad;

    public Libro(String titulo, String autor, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.estadoDisponibilidad = true;
    }

    public void actualizarEstado(boolean estado) {
        estadoDisponibilidad = estado;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {
        return estadoDisponibilidad;
    }
}