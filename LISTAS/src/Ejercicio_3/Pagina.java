package Ejercicio_3;

public class Pagina {
    private String url;
    private String titulo;

    public Pagina(String url, String titulo) {
        this.url = url;
        this.titulo = titulo;
    }

    public String getUrl() {
        return url;
    }

    public String getTitulo() {
        return titulo;
    }

    // Para mostrar la página de manera legible
    @Override
    public String toString() {
        return this.titulo + " (" + this.url + ")";
    }
}