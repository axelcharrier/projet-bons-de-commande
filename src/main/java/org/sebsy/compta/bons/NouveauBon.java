package org.sebsy.compta.bons;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

record NouveauBon(@NotNull Long fournisseurId, @NotEmpty List<@NotNull @Valid NouvelleLigne> lignes) {
    record NouvelleLigne(@NotNull Long articleId, @NotNull @Positive Integer quantite) {}
}
