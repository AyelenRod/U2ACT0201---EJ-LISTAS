package Ejercicio_3;

public class TestHistorial {

    public static void main(String[] args) {
        HistorialNavegacion miNavegador = new HistorialNavegacion();

        // Agregar páginas
        miNavegador.visitarPagina("https://www.google.com", "Google");
        miNavegador.visitarPagina("https://github.com", "GitHub");
        miNavegador.visitarPagina("https://stackoverflow.com", "Stack Overflow");

        // Mostrar historial ( Stack Overflow)
        miNavegador.mostrarHistorialCompleto();

        // Navegar atrás
        System.out.println("\n--- Navegando Atrás ---");
        miNavegador.navegarAtras();
        miNavegador.navegarAtras();
        miNavegador.navegarAtras();

        // Mostrar historial
        miNavegador.mostrarHistorialCompleto();

        //  Navegar adelante
        System.out.println("\n--- Navegando Adelante ---");
        miNavegador.navegarAdelante();
        miNavegador.navegarAdelante();

        //  Visitar nueva página (esto borrará "Stack Overflow" del futuro)
        System.out.println("\n--- Visitando Nueva Página ---");
        miNavegador.visitarPagina("https://www.wikipedia.org", "Wikipedia");

        //  Mostrar historial
        miNavegador.mostrarHistorialCompleto();

        // Intentar ir adelante
        miNavegador.navegarAdelante();

        // Buscar
        miNavegador.buscarEnHistorial("git");
        miNavegador.buscarEnHistorial("java");

        //  Probar límite de 10 páginas
        System.out.println("\n--- Probando Límite de 10 ---");
        miNavegador.visitarPagina("page1.com", "Page 1");
        miNavegador.visitarPagina("page2.com", "Page 2");
        miNavegador.visitarPagina("page3.com", "Page 3");
        miNavegador.visitarPagina("page4.com", "Page 4");
        miNavegador.visitarPagina("page5.com", "Page 5");
        miNavegador.visitarPagina("page6.com", "Page 6");
        miNavegador.visitarPagina("page7.com", "Page 7");

        System.out.println("Historial actual (10 páginas):");
        miNavegador.mostrarHistorialCompleto();

        miNavegador.visitarPagina("page8.com", "Page 8");

        System.out.println("Historial actualizado (Google eliminado):");
        miNavegador.mostrarHistorialCompleto(); // "Google" ya no debe estar.

        // Limpiar historial
        miNavegador.limpiarHistorial();
        miNavegador.mostrarHistorialCompleto();
    }
}
