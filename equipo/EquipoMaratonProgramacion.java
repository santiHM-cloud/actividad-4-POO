package equipo;

public class EquipoMaratonProgramacion {
    public static final int MINIMO = 2;
    public static final int MAXIMO = 3;
    public static final int LONGITUD_MAXIMA = 20;

    private String nombre;
    private String universidad;
    private String lenguaje;
    private int tamanoEquipo;
    private Programador[] programadores;

    public EquipoMaratonProgramacion(String nombre, String universidad, String lenguaje) {
        this.nombre = nombre;
        this.universidad = universidad;
        this.lenguaje = lenguaje;
        this.tamanoEquipo = 0;
        this.programadores = new Programador[MAXIMO];
    }

    public boolean estaCompleto() {
        return tamanoEquipo == MAXIMO;
    }

    public boolean cumpleMinimo() {
        return tamanoEquipo >= MINIMO;
    }

    public void anadir(Programador programador) {
        if (estaCompleto()) {
            throw new IllegalStateException("El equipo está completo. No se pudo añadir al programador.");
        }
        programadores[tamanoEquipo] = programador;
        tamanoEquipo++;
    }

    public static void validarObligatorio(String campo, String nombreCampo) {
        if (campo == null || campo.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + nombreCampo + " es obligatorio.");
        }
    }

    public static void validarCampo(String campo, String nombreCampo) {
        validarObligatorio(campo, nombreCampo);
        for (int i = 0; i < campo.length(); i++) {
            if (Character.isDigit(campo.charAt(i))) {
                throw new IllegalArgumentException("El campo " + nombreCampo + " solo puede tener texto, no dígitos.");
            }
        }
        if (campo.length() >= LONGITUD_MAXIMA) {
            throw new IllegalArgumentException("El campo " + nombreCampo + " debe tener menos de "
                    + LONGITUD_MAXIMA + " caracteres.");
        }
    }

    public int getTamanoEquipo() {
        return tamanoEquipo;
    }

    public String resumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("Equipo: ").append(nombre).append("\n");
        sb.append("Universidad: ").append(universidad).append("\n");
        sb.append("Lenguaje: ").append(lenguaje).append("\n");
        sb.append("Programadores (").append(tamanoEquipo).append("/").append(MAXIMO).append("):\n");
        for (int i = 0; i < tamanoEquipo; i++) {
            sb.append("  ").append(i + 1).append(". ").append(programadores[i]).append("\n");
        }
        sb.append("Equipo completo: ").append(estaCompleto() ? "Sí" : "No").append("\n");
        sb.append("Mínimo de ").append(MINIMO).append(" cumplido: ").append(cumpleMinimo() ? "Sí" : "No");
        return sb.toString();
    }
}
