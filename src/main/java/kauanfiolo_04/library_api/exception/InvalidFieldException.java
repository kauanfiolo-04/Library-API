package kauanfiolo_04.library_api.exception;

public class InvalidFieldException extends RuntimeException {
    private String field;

    public InvalidFieldException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
