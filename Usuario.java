import java.util.ArrayList;
import java.util.List;

public class Usuario {
    protected String nombre;
    protected String apellido;
    protected String identificacion;
    // Aplicar poliformismo para que un usuario pueda tener varios materiales
    protected List<Material> materialesPrestados;

    public Usuario(String nombre, String apellido, String identificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.identificacion = identificacion;
        materialesPrestados = new ArrayList<>();
    }

    public void prestarMaterial(Material material) {
        materialesPrestados.add(material);
    }

    public void devolverMaterial(Material material) {
        materialesPrestados.remove(material);
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    // Override del método getTipoUsuario para especificar que es un usuario general
    public String getTipoUsuario() {
        return "Usuario Estándar";
    }
}