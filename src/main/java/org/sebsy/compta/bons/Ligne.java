package org.sebsy.compta.bons;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "compo")
@IdClass(Ligne.Cle.class)
class Ligne {
    record Cle(Long article, Long bon) {}

    @Id
    @ManyToOne
    @JoinColumn(name = "id_art")
    Article article;
    @Id
    @ManyToOne
    @JoinColumn(name = "id_bon")
    Bon bon;
    @Column(name = "qte")
    int quantite;

    protected Ligne() {}

    Ligne(Bon bon, Article article, int quantite) {
        this.bon = bon;
        this.article = article;
        this.quantite = quantite;
    }

    BigDecimal getMontant() {
        return article.prix.multiply(BigDecimal.valueOf(quantite));
    }
}
