public class Revista extends Material {
    private int numeroEdicion;

    public Revista(String titulo, String autor, int numeroEdicion) {
        super(titulo, autor);
        this.numeroEdicion = numeroEdicion;
    }

    // Override
    @Override
    public void mostrarDetalles() {
        System.out.println("[REVISTA] " + titulo + " | Autor: " + autor + " | Edición N°: " + numeroEdicion);
    }
}