package kauanfiolo_04.library_api.controller.common;

import kauanfiolo_04.library_api.controller.dto.ResponseError;
import kauanfiolo_04.library_api.exception.DuplicatedRegisterException;
import kauanfiolo_04.library_api.exception.InvalidFieldException;
import kauanfiolo_04.library_api.exception.NotAllowedOperationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.validation.FieldError;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public ResponseError handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getFieldErrors();

        List<kauanfiolo_04.library_api.controller.dto.FieldError> errorsList = fieldErrors
            .stream()
            .map(f -> new kauanfiolo_04.library_api.controller.dto.FieldError(
                f.getField(), f.getDefaultMessage()
            ))
            .collect(Collectors.toList());

        return new ResponseError(
            HttpStatus.UNPROCESSABLE_CONTENT.value(),
            "Validation error.",
            errorsList
        );
    }

    @ExceptionHandler(DuplicatedRegisterException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseError handleDuplicatedRegisterException(DuplicatedRegisterException e) {
        return ResponseError.conflict(e.getMessage());
    }

    @ExceptionHandler(NotAllowedOperationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseError handleNotAllowedOperationException(NotAllowedOperationException e) {
        return ResponseError.defaultResponse(e.getMessage());
    }

    @ExceptionHandler(InvalidFieldException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public ResponseError handleInvalidFieldException(InvalidFieldException e) {
        return new ResponseError(
            HttpStatus.UNPROCESSABLE_CONTENT.value(),
            "Validation error.",
            List.of(new kauanfiolo_04.library_api.controller.dto.FieldError(
                e.getField(), e.getMessage()
            ))
        );
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseError handleNotTreatedErrors(RuntimeException e) {
        return new ResponseError(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "Unexpected error. Get in touch with administration.",
            List.of()
        );
    }
}
