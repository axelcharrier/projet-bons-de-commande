package org.sebsy.compta.bons;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
class Bon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    int numero;
    @Column(name = "date_cmde")
    LocalDateTime date;
    @Enumerated(EnumType.STRING)
    Statut statut = Statut.BROUILLON;
    @ManyToOne
    @JoinColumn(name = "id_fou")
    Fournisseur fournisseur;
    @OneToMany(mappedBy = "bon", cascade = CascadeType.PERSIST)
    List<Ligne> lignes = new ArrayList<>();

    protected Bon() {}

    Bon(int numero, LocalDateTime date, Fournisseur fournisseur) {
        this.numero = numero;
        this.date = date;
        this.fournisseur = fournisseur;
    }

    void ajouterLigne(Article article, int quantite) {
        if (!article.fournisseur.id.equals(fournisseur.id))
            throw new Conflit("L'article " + article.ref + " est vendu par un autre fournisseur");
        if (lignes.stream().anyMatch(l -> l.article.id.equals(article.id)))
            throw new Conflit("L'article " + article.ref + " est présent sur deux lignes");
        lignes.add(new Ligne(this, article, quantite));
    }

    BigDecimal getMontant() {
        return lignes.stream().map(Ligne::getMontant).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
