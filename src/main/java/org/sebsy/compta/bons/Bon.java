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

    BigDecimal getMontant() {
        return lignes.stream().map(Ligne::getMontant).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
