public class Estudiante extends Usuario {
    private String programa;

    public Estudiante(String nombre, String apellido, String identificacion, String programa) {
        super(nombre, apellido, identificacion);
        this.programa = programa;
    }

    // Override del método getTipoUsuario para especificar que es un estudiante
    @Override
    public String getTipoUsuario() {
        return "Estudiante de " + programa;
    }
}