package org.sebsy.compta.bons;

import java.util.HashMap;
import java.util.Map;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
class Erreurs extends ResponseEntityExceptionHandler {

    @ExceptionHandler
    ProblemDetail introuvable(Introuvable e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler
    ProblemDetail conflit(Conflit e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler
    ProblemDetail triInconnu(PropertyReferenceException e) {
        var erreur = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Tri impossible");
        erreur.setProperty("champs", Map.of("sort", "propriété inconnue : " + e.getPropertyName()));
        return erreur;
    }

    /** Deux créations simultanées ont pris le même numéro : il suffit de réessayer. */
    @ExceptionHandler
    ResponseEntity<ProblemDetail> numeroDejaPris(DataIntegrityViolationException e) {
        return ResponseEntity.status(503).header(HttpHeaders.RETRY_AFTER, "1")
                .body(ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE, "Numéro déjà pris, réessayez"));
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException e, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        var champs = new HashMap<String, String>();
        e.getFieldErrors().forEach(f -> champs.put(f.getField(), f.getDefaultMessage()));
        e.getBody().setProperty("champs", champs);
        return handleExceptionInternal(e, e.getBody(), headers, status, request);
    }
}
