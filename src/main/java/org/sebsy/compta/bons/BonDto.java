package org.sebsy.compta.bons;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

record BonDto(int numero, LocalDateTime date, String fournisseur, Statut statut,
              List<LigneDto> lignes, BigDecimal totalHt) {
    static BonDto of(Bon b) {
        return new BonDto(b.numero, b.date, b.fournisseur.nom, b.statut,
                b.lignes.stream().map(LigneDto::of).toList(), b.getMontant());
    }
}
