package org.sebsy.compta.bons;

import java.math.BigDecimal;

record LigneDto(String ref, String designation, int quantite, BigDecimal montant) {
    static LigneDto of(Ligne l) {
        return new LigneDto(l.article.ref, l.article.designation, l.quantite, l.getMontant());
    }
}
