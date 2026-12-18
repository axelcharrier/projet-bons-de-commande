package org.sebsy.compta.bons;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
class BonService {
    private final BonRepository bons;

    BonService(BonRepository bons) {
        this.bons = bons;
    }

    BonDto lire(int numero) {
        return bons.findByNumero(numero).map(BonDto::of).orElseThrow(() -> new Introuvable("Bon", numero));
    }
}
