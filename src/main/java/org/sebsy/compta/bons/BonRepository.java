package org.sebsy.compta.bons;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

interface BonRepository extends JpaRepository<Bon, Long> {
    Optional<Bon> findByNumero(int numero);
}
