import java.util.ArrayDeque;
import java.util.Deque;

public class HistorialNavegacion {
    private Deque<String> historial;

    public HistorialNavegacion() {
        this.historial = new ArrayDeque<>();
    }

    public void agregarPagina(String pagina) {
        historial.push(pagina);
        System.out.println("Página agregada: " + pagina);
    }

    public String retrocederPagina() {
        if (!historial.isEmpty()) {
            String paginaRetrocedida = historial.pop();
            System.out.println("Retrocediendo de: " + paginaRetrocedida);
            return paginaRetrocedida;
        }
        System.out.println("El historial está vacío, no se puede retroceder.");
        return null;
    }

    public String verPaginaActual() {
        if (!historial.isEmpty()) {
            return historial.peek();
        }
        return "El historial está vacío.";
    }

    public void mostrarHistorial() {
        System.out.println("\nContenido completo del historial:");
        if (historial.isEmpty()) {
            System.out.println("El historial está vacío.");
        } else {
            for (String pagina : historial) {
                System.out.println(pagina);
            }
        }
    }
}