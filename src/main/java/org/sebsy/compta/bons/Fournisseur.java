package org.sebsy.compta.bons;

import jakarta.persistence.*;

@Entity
class Fournisseur {
    @Id
    Long id;
    String nom;
}
