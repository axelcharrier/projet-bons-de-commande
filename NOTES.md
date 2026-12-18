# Notes

## Projet

Étape 3 : le bon créé depuis `bons.http` porte le numéro 12.

Étape 6

Prédiction : les quatre requêtes lisent le même plus grand numéro, donc une seule passe (201) et les
trois autres échouent en 500 sur la contrainte d'unicité.

Codes obtenus : 201, 500, 500, 500

    2026-12-18T16:33:57.825+01:00  WARN 40855 --- [bons-de-commande] [nio-8081-exec-5] org.hibernate.orm.jdbc.error             : (conn=426) Duplicate entry '13' for key 'uq_bon_numero'

Explication : les quatre transactions lisent le même maximum avant que l'une d'elles ait validé, puis
insèrent le même numéro. La contrainte `uq_bon_numero` n'en laisse passer qu'une.

Correction : l'erreur est traduite en 503 avec `Retry-After: 1`. Pas en 409, qui désigne dans le
contrat un article en cause. Codes après correction : 201, 503, 503, 503.
