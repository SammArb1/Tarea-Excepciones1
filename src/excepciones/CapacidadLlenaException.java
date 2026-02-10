package excepciones;

public class CapacidadLlenaException extends RuntimeException {
  public CapacidadLlenaException(String message) {
    super(message);
  }
}
