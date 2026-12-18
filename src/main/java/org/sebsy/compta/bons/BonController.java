package org.sebsy.compta.bons;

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
}
