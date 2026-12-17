Retour d'expérience  TP06

Nom :Chekina Fossie  
Projet :Reprendre un dépôt et livrer une version  
Version :1.0.0

1. Travail réalisé
- Analyse et nettoyage de l'historique Git.
- Amélioration du panier et de la gestion du stock.
- Création et mise à jour de la documentation.
- Préparation des branches et résolution du conflit entre `arrondi` et `nouvelle-tva`.
- Création du changelog et du tag annoté `v1.0.0`.

2. Commits et preuves
- Commit de nettoyage et de documentation.
- Commit de résolution du conflit.
- Commit `0150a01` : ajout du CHANGELOG.
- Tag annoté `v1.0.0`.

3. Difficultés rencontrées
- Comprendre les conflits lorsque deux branches modifient la même méthode.
- Distinguer les différents dépôts Git utilisés pendant le TP.
- Résoudre le conflit tout en conservant les deux améliorations.

4. Solutions apportées
J'ai combiné le taux de TVA de 5,5 % avec l'arrondi à deux décimales. Le test du panier affiche 16,35 € TTC pour 10 € et 5,50 € HT.

 5. Améliorations possibles
- Ajouter des tests automatisés avec JUnit.
- Mettre en place une intégration continue avec GitHub Actions.
- Améliorer la gestion des montants avec BigDecimal en Java.

6. Bilan
Ce TP m'a permis de mieux comprendre la gestion des branches, les conflits Git, la documentation et la préparation d'une livraison logicielle.