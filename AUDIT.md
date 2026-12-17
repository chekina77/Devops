Rapport d'audit du dépôt

1. Objectif
Analyser le dépôt inventaire-legacy afin d'identifier les problèmes de code, de gestion des versions et de sécurité.

 2. Problèmes identifiés
- Présence de fichiers sensibles dans l'historique Git, notamment `.env`.
- Présence de fichiers temporaires et de sauvegarde.
- Gestion des prix et des quantités nécessitant des contrôles.
- Documentation initiale insuffisante.

3. Actions réalisées
- Nettoyage de l'historique Git avec BFG Repo-Cleaner.
- Suppression des fichiers sensibles et temporaires de l'historique.
- Ajout de règles dans `.gitignore`.
- Création d'un fichier `.env.example` sans véritables secrets.
- Amélioration de la gestion du panier et du stock.
- Ajout de tests pour le stock.

 4. Vérifications
- Compilation Java avec `javac src/*.java`.
- Exécution des tests avec `java -cp src StockTest`.
- Vérification de l'absence des fichiers sensibles dans les branches nettoyées.

 5. Recommandations
- Ne jamais versionner de véritables secrets.
- Révoquer et renouveler tout secret qui aurait été exposé.
- Utiliser des Pull Requests et des revues de code avant les fusions.
- Maintenir une documentation à jour.
- Si le dépôt avait été public, informer les utilisateurs et collaborateurs que l'historique Git a été réécrit.
 Leur demander de supprimer leurs anciennes copies locales et de récupérer une nouvelle copie du dépôt. 
Prévenir que les anciennes données sensibles peuvent rester accessibles dans des clones ou des forks. 
Révoquer et renouveler immédiatement tout secret exposé.

6. Conclusion
Le dépôt a été nettoyé et amélioré afin de faciliter sa maintenance et sa livraison.
