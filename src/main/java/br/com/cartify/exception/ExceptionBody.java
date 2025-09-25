package br.com.cartify.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter
public class ExceptionBody {
    private final Instant timestamp;
    private final String field;
    private final String invalidValue;
    private final String errorMessage;


}