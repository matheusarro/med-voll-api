package med.voll.api.infra.exception;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Arrays;
import java.util.List;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorMessage> NotFoundExceptionHandler(EntityNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorMessage(exception.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ValidationErrorsData>> MethodArgumentNotValidExceptionHandler(MethodArgumentNotValidException exception) {
        List<FieldError> errors = exception.getFieldErrors();
        return ResponseEntity.badRequest().body(errors.stream().map(ValidationErrorsData::new).toList());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorMessage> IllegalArgumentException(IllegalArgumentException exception) {
        return ResponseEntity.badRequest().body(new ErrorMessage(exception.getMessage()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorMessage> handleJsonParseError(HttpMessageNotReadableException ex) {
        String message = "Erro na leitura do JSON: verifique se os valores enviados são válidos.";

        if (ex.getCause() instanceof InvalidFormatException invalidFormatEx) {
            String fieldName = invalidFormatEx.getPath().isEmpty()
                    ? "desconhecido"
                    : invalidFormatEx.getPath().get(0).getFieldName();

            Object invalidValue = invalidFormatEx.getValue();

            if (invalidFormatEx.getTargetType().isEnum()) {
                String validValues = Arrays.toString(invalidFormatEx.getTargetType().getEnumConstants());
                message = String.format(
                        "Valor '%s' inválido para o campo '%s'. Valores aceitos: %s",
                        invalidValue, fieldName, validValues
                );
            } else {
                message = String.format(
                        "Valor '%s' inválido para o campo '%s'. Tipo esperado: %s",
                        invalidValue, fieldName, invalidFormatEx.getTargetType().getSimpleName()
                );
            }
        }

        return ResponseEntity.badRequest().body(new ErrorMessage(message));
    }

    public record ErrorMessage(String message) {}

    public record ValidationErrorsData(String field, String message) {
        public ValidationErrorsData(FieldError error) {
            this(error.getField(), error.getDefaultMessage());
        }
    }
}
