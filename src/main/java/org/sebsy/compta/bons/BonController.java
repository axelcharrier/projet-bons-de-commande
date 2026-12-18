package org.sebsy.compta.bons;

import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
class BonController {
    private final BonService service;

    BonController(BonService service) {
        this.service = service;
    }

    @GetMapping("/bons/{numero}")
    BonDto lire(@PathVariable int numero) {
        return service.lire(numero);
    }

    @PostMapping("/bons")
    ResponseEntity<BonDto> creer(@Valid @RequestBody NouveauBon demande) {
        var bon = service.creer(demande);
        return ResponseEntity.created(URI.create("/api/bons/" + bon.numero())).body(bon);
    }
}
