package claudia.parser;

/**
 * Un paso de la comunicación entre el analizador léxico y el sintáctico:
 * el sintáctico pide un token (lo que espera según la gramática), el léxico
 * entrega el siguiente token de la entrada y el sintáctico decide qué hacer.
 */
public class EventoComunicacion {
    public final int paso;
    /** Lo que solicita el sintáctico (p. ej. "SENSOR" o "sincronizar"). */
    public final String solicitud;
    /** Tipo del token entregado por el léxico. */
    public final String tokenEntregado;
    public final String lexema;
    public final int linea;
    /** ACEPTADO, ERROR, DESCARTADO o FIN. */
    public final String resultado;

    public EventoComunicacion(int paso, String solicitud, String tokenEntregado,
            String lexema, int linea, String resultado) {
        this.paso = paso;
        this.solicitud = solicitud;
        this.tokenEntregado = tokenEntregado;
        this.lexema = lexema;
        this.linea = linea;
        this.resultado = resultado;
    }
}
