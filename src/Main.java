public class Main {

    public static void main(String[] args) {
        // Crea una instancia de la clase de historial
        HistorialNavegacion navegador = new HistorialNavegacion();

        // 1. Agrega 3 páginas web
        navegador.agregarPagina("google.com");
        navegador.agregarPagina("youtube.com");
        navegador.agregarPagina("github.com");

        // 2. Retrocede una página (pop)
        navegador.retrocederPagina();

        // 3. Consulta en qué página estás (peek)
        System.out.println("Página actual: " + navegador.verPaginaActual());

        // 4. Agrega una nueva página
        navegador.agregarPagina("openai.com");

        // 5. Muestra todo el contenido de la pila
        navegador.mostrarHistorial();
    }
}