package Ejercicio_2;

import java.util.ArrayList;
import java.util.Collections;

public class Playlist {

    private ArrayList<Cancion> canciones;
    // Un índice para saber qué canción está "sonando" o "seleccionada"
    private int indiceActual;

    public Playlist() {
        this.canciones = new ArrayList<>();
        // -1 indica que la playlist está vacía o detenida
        this.indiceActual = -1;
    }

    // 1. Agregar una canción a la playlist
    public void agregarCancion(String titulo, String artista) {
        Cancion nuevaCancion = new Cancion(titulo, artista);
        canciones.add(nuevaCancion);
        System.out.println("Canción agregada: " + nuevaCancion);

        // Si es la primera canción que se agrega, se convierte en la actual.
        if (indiceActual == -1) {
            indiceActual = 0;
        }
    }

    // 2. Reproducir la siguiente canción (con lógica circular)
    public void reproducirSiguiente() {
        if (canciones.isEmpty()) {
            System.out.println("Playlist vacía. No se puede reproducir.");
            return;
        }

        // Lógica circular: (indice + 1) % tamaño
        indiceActual = (indiceActual + 1) % canciones.size();

        System.out.println("Reproduciendo: " + canciones.get(indiceActual));
    }

    // 3. Reproducir la canción anterior (con lógica circular)
    public void reproducirAnterior() {
        if (canciones.isEmpty()) {
            System.out.println("Playlist vacía. No se puede reproducir.");
            return;
        }

        // Lógica circular inversa
        indiceActual = indiceActual - 1;
        if (indiceActual < 0) {
            // Si estábamos en 0, pasamos al final de la lista
            indiceActual = canciones.size() - 1;
        }

        System.out.println("Reproduciendo: " + canciones.get(indiceActual));
    }

    // 4. Eliminar la canción actual
    public void eliminarCancionActual() {
        if (indiceActual == -1 || canciones.isEmpty()) {
            System.out.println("No hay ninguna canción seleccionada para eliminar.");
            return;
        }

        Cancion eliminada = canciones.remove(indiceActual);
        System.out.println("Canción eliminada: " + eliminada);

        if (canciones.isEmpty()) {
            // Si la lista quedó vacía
            indiceActual = -1;
        } else {
            // el índice ahora apunta a la siguiente canción.
            indiceActual = indiceActual % canciones.size();
        }
    }

    // 5. Mostrar la canción actual
    public void mostrarCancionActual() {
        if (indiceActual == -1 || canciones.isEmpty()) {
            System.out.println("Playlist detenida o vacía.");
        } else {
            System.out.println("Sonando ahora: " + canciones.get(indiceActual));
        }
    }

    // 6. Mostrar todas las canciones en la playlist
    public void mostrarTodas() {
        System.out.println("\n--- Playlist Completa (" + canciones.size() + " canciones) ---");
        if (canciones.isEmpty()) {
            System.out.println("La playlist está vacía.");
            return;
        }

        for (int i = 0; i < canciones.size(); i++) {
            String prefijo = (i == indiceActual) ? "-> " : "   ";
            System.out.println(prefijo + (i + 1) + ". " + canciones.get(i));
        }
        System.out.println("-------------------------------------");
    }

    // 7. Modo aleatorio (shuffle)
    public void modoAleatorio() {
        if (canciones.isEmpty()) {
            System.out.println("Playlist vacía. No se puede reproducir en aleatorio.");
            return;
        }

        // 1. Se crea una copia de la lista original
        ArrayList<Cancion> listaAleatoria = new ArrayList<>(canciones);

        // 2. Se revuleve la lista copiada
        Collections.shuffle(listaAleatoria);

        // 3. Se muestra la lista revuelta
        System.out.println("\n--- Modo Aleatorio (Shuffle) ---");
        for (Cancion c : listaAleatoria) {
            System.out.println("Reproduciendo (aleatorio): " + c);
        }
        System.out.println("--- Fin Modo Aleatorio ---");
    }
}