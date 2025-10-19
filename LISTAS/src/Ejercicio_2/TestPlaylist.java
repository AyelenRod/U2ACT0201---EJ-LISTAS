package Ejercicio_2;

public class TestPlaylist {

    public static void main(String[] args) {
        Playlist miMusica = new Playlist();

        //  Agregar canciones
        System.out.println("--- Agregando Canciones ---");
        miMusica.agregarCancion("Bohemian Rhapsody", "Queen");
        miMusica.agregarCancion("Hotel California", "Eagles");
        miMusica.agregarCancion("Stairway to Heaven", "Led Zeppelin");
        miMusica.agregarCancion("Imagine", "John Lennon");

        // Mostrar todas
        miMusica.mostrarTodas();

        // Mostrar actual
        miMusica.mostrarCancionActual();

        //  Reproducir siguiente
        System.out.println("\n--- Probando Siguiente ---");
        miMusica.reproducirSiguiente(); // Suena Hotel California
        miMusica.reproducirSiguiente(); // Suena Stairway to Heaven

        // Reproducir anterior
        System.out.println("\n--- Probando Anterior ---");
        miMusica.reproducirAnterior(); // Suena Hotel California

        // Mostrar todas
        miMusica.mostrarTodas();

        // Eliminar la canción actual
        System.out.println("\n--- Eliminando Canción Actual ---");
        miMusica.eliminarCancionActual();

        //  Mostrar todas después de eliminar
        miMusica.mostrarTodas();
        miMusica.mostrarCancionActual(); // Verificamos

        // Probar circularidad
        System.out.println("\n--- Probando Circularidad (Siguiente) ---");
        miMusica.reproducirSiguiente(); // Suena Imagine
        miMusica.reproducirSiguiente(); // Debería sonar Bohemian Rhapsody (circular)

        // Probar circularidad inversa
        System.out.println("\n--- Probando Circularidad (Anterior) ---");
        miMusica.reproducirAnterior(); // Debería sonar Imagine (circular)

        // Reto: Modo Aleatorio
        miMusica.modoAleatorio();

        // Verificacion de que el modo aleatorio no afectó el orden original
        System.out.println("\n--- Verificando orden original post-aleatorio ---");
        miMusica.mostrarTodas();
    }
}
