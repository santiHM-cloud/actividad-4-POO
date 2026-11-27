package pruebaexcepciones;

import java.util.ArrayList;
import java.util.List;

public class PruebaExcepciones {
    public static List<String> ejecutar() {
        List<String> pantalla = new ArrayList<>();

        try {
            pantalla.add("Ingresando al primer try");
            int dividendo = 10000;
            int divisor = 0;
            double cociente = dividendo / divisor;
            pantalla.add("Después de la división");
        } catch (ArithmeticException e) {
            pantalla.add("División por cero");
        } finally {
            pantalla.add("Ingresando al primer finally");
        }

        try {
            pantalla.add("Ingresando al segundo try");
            Object objeto = null;
            objeto.toString();
            pantalla.add("Imprimiendo objeto");
        } catch (ArithmeticException e) {
            pantalla.add("División por cero");
        } catch (Exception e) {
            pantalla.add("Ocurrió una excepción");
        } finally {
            pantalla.add("Ingresando al segundo finally");
        }
        return pantalla;
    }
}
