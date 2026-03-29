public abstract class Material {
    protected String titulo;
    protected String autor;
    protected boolean estadoDisponibilidad;

    public Material(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.estadoDisponibilidad = true;
    }

    public void actualizarEstadoMaterial(boolean estado) {
        estadoDisponibilidad = estado;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {
        return estadoDisponibilidad;
    }

    public abstract void mostrarDetalles();
}