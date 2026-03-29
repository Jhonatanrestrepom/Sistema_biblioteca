import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("SISTEMA DE BIBLIOTECA - JHONATAN\n");

        Biblioteca biblioteca = new Biblioteca();

        // Crear materiales usando Polimorfismo de superclase y subclases
        Material libro1 = new Libro("Ensayo sobre la ceguera", "José Saramago", "Novela");
        Material libro2 = new Libro("Las venas abiertas de América Latina", "Eduardo Galeano", "Ensayo");
        Material revista1 = new Revista("National Geographic", "Varios", 205);

        // Crear usuarios
        Usuario usuarioGeneral = new Usuario("Jhonatan", "Restrepo", "12345678");
        Usuario estudiante = new Estudiante("Nathaly", "Santamaria", "87654321", "Ingeniería de Sistemas");

        // Usar métodos polimórficos para agregar materiales a la biblioteca
        biblioteca.agregarMaterial(libro1);
        biblioteca.agregarMaterial(Arrays.asList(libro2, revista1));

        biblioteca.registrarUsuario(usuarioGeneral);
        biblioteca.registrarUsuario(estudiante);

        // Mostrar inventario de la biblioteca
        biblioteca.mostrarInventario();

        System.out.println("\n--- PERFILES DE USUARIO ---");
        System.out.println(usuarioGeneral.getNombre() + ": " + usuarioGeneral.getTipoUsuario());
        System.out.println(estudiante.getNombre() + ": " + estudiante.getTipoUsuario());

        // Probar sistema de préstamos
        System.out.println("\n--- GESTIÓN DE PRÉSTAMOS ---");
        biblioteca.prestarMaterial(estudiante, libro1);
        biblioteca.prestarMaterial(usuarioGeneral, revista1);

        // Intentar prestar el mismo libro otra vez
        biblioteca.prestarMaterial(usuarioGeneral, libro1);

        // Devoluciones
        System.out.println("\n--- DEVOLUCIONES ---");
        biblioteca.devolverMaterial(estudiante, libro1);

        System.out.println("\nFIN DEL PROGRAMA");
    }
}