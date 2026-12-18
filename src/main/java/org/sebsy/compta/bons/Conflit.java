package org.sebsy.compta.bons;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
class Conflit extends RuntimeException {
    Conflit(String message) {
        super(message);
    }
}
