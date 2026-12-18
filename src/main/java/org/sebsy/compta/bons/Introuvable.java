package org.sebsy.compta.bons;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
class Introuvable extends RuntimeException {
    Introuvable(String quoi, Object id) {
        super(quoi + " " + id + " introuvable");
    }
}
