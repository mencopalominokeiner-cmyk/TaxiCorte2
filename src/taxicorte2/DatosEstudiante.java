package taxicorte2;

/**
 * Datos del curso y del estudiante (usados en "Acerca De" y en "Salir").
 * >>> CAMBIA AQUI TU NOMBRE, IDENTIFICACION Y NOTA DE AUTOEVALUACION <<<
 */
public class DatosEstudiante {

    public static final String NOMBRE = "JANECKER OSCARELIS LEON ROMERO";
    public static final String IDENTIFICACION = "1127957627";
    public static final String NOTA_AUTOEVALUACION = "5.0";

    public static final String CURSO = "TSI302 - PROGRAMACION ORIENTADO A OBJETOS";
    public static final String GRUPO = "E192 - TEMA A";
    public static final String CORTE = "2";
    public static final String PROGRAMA = "Tec. Desarrollo de Sistemas Informaticos";
    public static final String DOCENTE = "Mag. Carlos Adolfo Beltran Castro";

    public static String datosCurso() {
        return "Curso: " + CURSO
                + "\nGrupo: " + GRUPO + "   Corte: " + CORTE
                + "\nPrograma: " + PROGRAMA
                + "\nDocente: " + DOCENTE;
    }

    public static String datosEstudiante() {
        return "Estudiante: " + NOMBRE
                + "\nIdentificacion: " + IDENTIFICACION
                + "\nNota de autoevaluacion: " + NOTA_AUTOEVALUACION;
    }
}
