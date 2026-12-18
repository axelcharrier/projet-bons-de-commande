package org.sebsy.compta.bons;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
class Article {
    @Id
    Long id;
    String ref;
    String designation;
    BigDecimal prix;
    @ManyToOne
    @JoinColumn(name = "id_fou")
    Fournisseur fournisseur;
}
