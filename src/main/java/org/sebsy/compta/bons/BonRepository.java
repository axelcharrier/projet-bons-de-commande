package org.sebsy.compta.bons;

import java.util.Optional;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

interface BonRepository extends JpaRepository<Bon, Long> {
    Optional<Bon> findByNumero(int numero);

    Page<Bon> findByFournisseurId(Long id, Pageable page);

    @Query("select coalesce(max(numero), 0) from Bon")
    int dernierNumero();
}
