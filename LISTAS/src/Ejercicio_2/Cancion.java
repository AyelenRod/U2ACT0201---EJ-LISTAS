package Ejercicio_2;

public class Cancion {
    private String titulo;
    private String artista;

    public Cancion(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    // Representación en String de la canción para mostrarla fácilmente.
    @Override
    public String toString() {
        return this.titulo + " - " + this.artista;
    }
}
