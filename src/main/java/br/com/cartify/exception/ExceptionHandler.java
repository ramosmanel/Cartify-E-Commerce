package br.com.cartify.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ExceptionBody>> handleValidationExceptions(MethodArgumentNotValidException ex) {

        List<ExceptionBody> errors = new ArrayList<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();
            String errorMsg = error.getDefaultMessage();
            String rejectedValue = error.getRejectedValue() != null ? error.getRejectedValue().toString() : null;

            errors.add(new ExceptionBody(Instant.now(),fieldName, rejectedValue, errorMsg));
        });

        return ResponseEntity.unprocessableEntity().body(errors);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(EmailAlreadyInUseRuntimeException.class)
    public ResponseEntity<ExceptionBody> handleEmailConflict() {
        ExceptionBody body = new ExceptionBody(
                Instant.now(),
                "email",
                "email",
                "E-mail já cadastrado"
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }
}

