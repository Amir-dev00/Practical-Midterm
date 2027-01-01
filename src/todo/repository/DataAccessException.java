package todo.repository;

public class DataAccessException extends IllegalStateException {
    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
