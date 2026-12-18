package org.sebsy.compta.bons;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
class BonService {
    private final BonRepository bons;
    private final FournisseurRepository fournisseurs;
    private final ArticleRepository articles;

    BonService(BonRepository bons, FournisseurRepository fournisseurs, ArticleRepository articles) {
        this.bons = bons;
        this.fournisseurs = fournisseurs;
        this.articles = articles;
    }

    BonDto lire(int numero) {
        return bons.findByNumero(numero).map(BonDto::of).orElseThrow(() -> new Introuvable("Bon", numero));
    }

    Page<BonDto> parFournisseur(Long id, Pageable page) {
        if (!fournisseurs.existsById(id)) throw new Introuvable("Fournisseur", id);
        return bons.findByFournisseurId(id, page).map(BonDto::of);
    }

    BonDto creer(NouveauBon demande) {
        var fournisseur = fournisseurs.findById(demande.fournisseurId())
                .orElseThrow(() -> new Introuvable("Fournisseur", demande.fournisseurId()));
        var date = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS); // précision de la colonne
        var bon = new Bon(bons.dernierNumero() + 1, date, fournisseur);
        for (var l : demande.lignes()) {
            var article = articles.findById(l.articleId())
                    .orElseThrow(() -> new Introuvable("Article", l.articleId()));
            bon.ajouterLigne(article, l.quantite());
        }
        return BonDto.of(bons.save(bon));
    }
}
