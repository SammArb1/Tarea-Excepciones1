package excepciones;

public class LibroNoExisteException extends RuntimeException {
  public LibroNoExisteException(String message) {
    super(message);
  }
}
