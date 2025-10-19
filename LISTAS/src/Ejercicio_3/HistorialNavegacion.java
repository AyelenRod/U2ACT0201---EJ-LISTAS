package Ejercicio_3;

import java.util.ArrayList;

public class HistorialNavegacion {

    private ArrayList<Pagina> historial;
    private int indiceActual; // Apunta a la página que estamos viendo

    public HistorialNavegacion() {
        this.historial = new ArrayList<>();
        // -1 indica que el historial está vacío
        this.indiceActual = -1;
    }

    // Visitar una nueva página
    public void visitarPagina(String url, String titulo) {
        Pagina nuevaPagina = new Pagina(url, titulo);
        System.out.println("Visitando: " + nuevaPagina);

        // Si el historial está vacío
        if (indiceActual < historial.size() - 1) {
            // Elimina todos los elementos desde (indiceActual + 1) hasta el final
            historial.subList(indiceActual + 1, historial.size()).clear();
        }

        // Si el historial ya tiene 10 páginas, eliminamos la más antigua
        if (historial.size() == 10) {
            historial.remove(0);
            if (indiceActual > 0) {
                indiceActual--;
            }
        }

        // Agregamos la nueva página al final de la lista
        historial.add(nuevaPagina);
        // Actualizamos el índice para que apunte a la nueva página (la última)
        indiceActual = historial.size() - 1;
    }

    // 2. Navegar hacia atrás
    public void navegarAtras() {
        if (indiceActual > 0) {
            indiceActual--;
            System.out.println("<- Atrás: " + historial.get(indiceActual));
        } else {
            System.out.println("No se puede ir más atrás.");
        }
    }

    // 3. Navegar hacia adelante
    public void navegarAdelante() {
        if (indiceActual < historial.size() - 1) {
            indiceActual++;
            System.out.println("-> Adelante: " + historial.get(indiceActual));
        } else {
            System.out.println("No se puede ir más adelante.");
        }
    }

    // 4. Mostrar el historial completo
    public void mostrarHistorialCompleto() {
        System.out.println("\n--- Historial de Navegación ---");
        if (historial.isEmpty()) {
            System.out.println("El historial está vacío.");
            return;
        }

        for (int i = 0; i < historial.size(); i++) {
            String prefijo = (i == indiceActual) ? "-> " : "   ";
            System.out.println(prefijo + historial.get(i));
        }
        System.out.println("---------------------------------");
    }

    // 5. Buscar en el historial por título o URL
    public void buscarEnHistorial(String termino) {
        System.out.println("\n--- Buscando '" + termino + "' ---");
        boolean encontrada = false;
        String terminoLower = termino.toLowerCase();

        for (Pagina p : historial) {
            // Buscamos en el título O en la URL
            if (p.getTitulo().toLowerCase().contains(terminoLower) || p.getUrl().toLowerCase().contains(terminoLower)) {
                System.out.println("Encontrada: " + p);
                encontrada = true;
            }
        }

        if (!encontrada) {
            System.out.println("No se encontraron coincidencias.");
        }
    }

    // 6. Limpiar el historial
    public void limpiarHistorial() {
        historial.clear();
        indiceActual = -1;
        System.out.println("\nHistorial limpiado con éxito.");
    }
}
