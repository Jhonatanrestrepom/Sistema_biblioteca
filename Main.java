public class Main {

    public static void main(String[] args) {

        System.out.println("SISTEMA DE BIBLIOTECA");

        Biblioteca biblioteca = new Biblioteca();

        // Crear libros
        Libro libro1 = new Libro("Ensayo sobre la ceguera", "José Saramago", "Novela");
        Libro libro2 = new Libro("Las venas abiertas de américa latina", "Eduardo Galeado", "Ensayo");

        // Crear usuario
        Usuario usuario1 = new Usuario("Jhonatan", "Restrepo", "12345678");

        // Registrar datos
        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);

        biblioteca.registrarUsuario(usuario1);

        System.out.println("Libros registrados en la biblioteca");
        System.out.println("- " + libro1.getTitulo());
        System.out.println("- " + libro2.getTitulo());

        System.out.println("\nUsuario registrado:");
        System.out.println("Nombre: " + usuario1.getNombre() + " " + usuario1.getApellido());
        // Prestar libro
        System.out.println("\nPrestando libro...");
        biblioteca.prestarLibro(usuario1, libro1);

        // Intentar prestar el mismo libro otra vez
        System.out.println("\nIntentando prestar el mismo libro nuevamente...");
        biblioteca.prestarLibro(usuario1, libro1);

        // Devolver libro
        System.out.println("\nDevolviendo libro...");
        biblioteca.devolverLibro(usuario1, libro1);

        System.out.println("\nFIN DEL PROGRAMA");
    }
}