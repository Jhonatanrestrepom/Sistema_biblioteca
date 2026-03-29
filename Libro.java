public class Libro extends Material {
    private String genero;

    public Libro(String titulo, String autor, String genero) {
        super(titulo, autor);
        this.genero = genero;
    }

    // Override
    @Override
    public void mostrarDetalles() {
        System.out.println("[LIBRO] " + titulo + " | Autor: " + autor + " | Género: " + genero);
    }
}