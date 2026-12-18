# Projet — Bons de commande

> Module *Atelier Spring Boot* · Séances 3 et 4 · Après le TP 04 · Durée estimée : 3h45 · Niveau : intermédiaire

## Objectifs d'apprentissage

À l'issue de ce projet, vous êtes capable de :

- livrer une API qui respecte un contrat écrit, jalon par jalon ;
- refuser une demande invalide et dire au client quoi corriger, en `ProblemDetail` ;
- paginer une collection dans un format stable.

## Contexte

Les bons de la quincaillerie se tapent aujourd'hui dans un tableur, puis dans `compta`. Son
logiciel de caisse doit créer et relire les bons par API. Je joue le client : une question sur le
besoin se pose à moi.

## Prérequis

- Le projet du TP 04 de l'un des deux membres du binôme, `./mvnw test` vert, sur un dépôt Git que
  les deux partagent (GitHub, GitLab ou celui de l'école).
- Le dossier `starter/` de l'archive : les tests des quatre jalons, à copier dans le projet.

## Le contrat

| Requête | Succès | Refus |
| --- | --- | --- |
| `GET /api/bons/{numero}` | `200`, le bon | `404`, numéro inconnu |
| `POST /api/bons` | `201`, `Location: /api/bons/{numero}`, le bon créé en `BROUILLON` | `400`, demande invalide ; `404`, fournisseur ou article inconnu ; `409`, article vendu par un autre fournisseur, ou présent sur deux lignes |
| `GET /api/fournisseurs/{id}/bons?page=0&size=2` | `200`, une page de bons | `400`, tri sur une propriété inconnue ; `404`, fournisseur inconnu |

Ce que l'API envoie, pour le bon 3 de la base de départ :

```json
{"numero":3,"date":"2026-04-03T17:30:00","fournisseur":"Dubois & Fils","statut":"LIVRE",
 "lignes":[{"ref":"D01","designation":"Boulon laiton 5 x 40 mm (sachet de 10)","quantite":25,"montant":110.00},
           {"ref":"D03","designation":"Boulon acier zingué 4 x 40 mm (sachet de 10)","quantite":40,"montant":72.00},
           {"ref":"D04","designation":"Coffret mèches à bois","quantite":15,"montant":183.75}],
 "totalHt":365.75}
```

Ce que le client envoie pour créer un bon :

```json
{"fournisseurId":3,"lignes":[{"articleId":6,"quantite":20},{"articleId":8,"quantite":2}]}
```

Le numéro, la date, le statut et le total sont calculés par l'API, jamais reçus. Une erreur
sort en `ProblemDetail` ; un `400` y ajoute une propriété `champs`, un objet qui associe chaque
champ refusé à son message, et le `detail` d'un `409` nomme la référence de l'article en cause.

## Instructions

Un jalon est fini quand ses tests passent : `./mvnw test -Dtest='Jalon1Test'`, et ainsi de suite.
Un commit par jalon, dont le message commence par `Jalon N`. Toutes les 30 minutes, je passe :
montrez-moi le dernier test vert. Vos réponses vont dans `NOTES.md`, sous `## Projet`.

### Socle

1. Copiez le contenu de `starter/` à la racine du projet.
2. **Jalon 1, lire un bon.** Les records `BonDto` et `LigneDto` du contrat, un `BonRepository`,
   un `BonService` transactionnel, la route `GET`. Le total vient de `Bon.getMontant()`.
3. **Jalon 2, créer un bon.** Le record `NouveauBon` et ses lignes, avec leurs contraintes : un
   fournisseur, au moins une ligne, des quantités positives. Le numéro vaut le plus grand numéro
   existant plus un. Les lignes passent par `Bon.ajouterLigne` ; un article d'un autre fournisseur
   lève `Conflit`, une `RuntimeException` comme `Introuvable`, à écrire si votre TP 04 ne l'a pas. Créez un bon depuis votre fichier `.http` et notez son numéro.
4. **Jalon 3, refuser juste.** Un `@RestControllerAdvice` qui traduit `Introuvable` en `404` et
   `Conflit` en `409`, et ajoute `champs` au `400` de la validation. Retirez alors les
   `@ResponseStatus` de vos exceptions. Un article présent sur deux lignes ne doit plus finir en
   `500` : à vous de trouver qui le refuse, et de le traduire.
5. **Jalon 4, paginer.** La route des bons d'un fournisseur. Configurez la sérialisation des
   pages en `VIA_DTO`. Un tri sur une propriété inconnue rend `400` : l'exception à traduire se
   lit dans le journal, package compris.

### Approfondissement

6. **Prédiction** : quatre bons créés au même instant, que reçoivent les quatre clients ?
   Écrivez-le. Puis mettez dans `bon.json` le corps de création du contrat, lancez l'application
   et provoquez-le (Git Bash sous Windows) :

   ```bash
   for i in 1 2 3 4; do
     curl -s -o /dev/null -w "%{http_code}\n" -X POST localhost:8081/api/bons \
       -H 'Content-Type: application/json' -d @bon.json &
   done; wait
   ```

   Copiez les quatre codes et une ligne `Duplicate entry …` du journal. Expliquez la cause, et
   faites que le client reçoive un code qui lui dise de réessayer. Committez.

## Restitution

En fin de séance 4, cinq minutes par binôme : une démo jalon par jalon depuis votre fichier
`.http`, une requête refusée et son `ProblemDetail`, un choix de conception défendu, une panne
rencontrée et le message qui l'a expliquée.

## Livrables

Le dépôt du binôme, un commit par jalon ; dans `NOTES.md`, section `## Projet`, le numéro du bon de
l'étape 3, et pour l'approfondissement la prédiction, les codes, la ligne et l'explication de
l'étape 6.

**Terminé quand :** `./mvnw test` passe en entier, les quatre `JalonNTest` compris, et l'historique
Git porte un commit par jalon. Les tests supportent les bons que vous avez créés à la main.
