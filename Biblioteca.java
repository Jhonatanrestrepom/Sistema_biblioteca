import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Material> listaMateriales;
    private List<Usuario> listaUsuarios;

    public Biblioteca() {
        listaMateriales = new ArrayList<>();
        listaUsuarios = new ArrayList<>();
    }

    // --- POLIMORFISMO: Sobrecarga de métodos (Overloading) ---

    // Opción 1: Agregar un solo material
    public void agregarMaterial(Material material) {
        listaMateriales.add(material);
    }

    // Opción 2: Agregar una lista de materiales
    public void agregarMaterial(List<Material> nuevosMateriales) {
        listaMateriales.addAll(nuevosMateriales);
    }

    public void registrarUsuario(Usuario usuario) {
        listaUsuarios.add(usuario);
    }

    public void prestarMaterial(Usuario usuario, Material material) {
        if (material.isDisponible()) {
            usuario.prestarMaterial(material);
            material.actualizarEstadoMaterial(false);
            System.out.println("-> Éxito: '" + material.getTitulo() + "' prestado a " + usuario.getNombre());
        } else {
            System.out.println("-> Error: '" + material.getTitulo() + "' no está disponible en este momento.");
        }
    }

    public void devolverMaterial(Usuario usuario, Material material) {
        usuario.devolverMaterial(material);
        material.actualizarEstadoMaterial(true);
        System.out.println("-> Éxito: '" + material.getTitulo() + "' ha sido devuelto.");
    }

    public void mostrarInventario() {
        System.out.println("\n--- INVENTARIO DE LA BIBLIOTECA ---");
        for (Material m : listaMateriales) {
            m.mostrarDetalles();
        }
    }
}