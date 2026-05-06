package io.github.egorshramko.externalservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class InvalidTinException extends RuntimeException {
    public InvalidTinException(String message) {
        super(message);
    }
}
