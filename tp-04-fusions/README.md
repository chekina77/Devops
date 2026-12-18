# TP 04 - Maîtriser les fusions Git

Ce dossier contient le livrable du TP04 réalisé avec un dépôt Git indépendant nommé merge-lab.

## Contenu

- merge-lab-rendu/ : copie lisible des fichiers du TP, dont fichier.txt et journal.md.
- merge-lab.bundle : sauvegarde Git contenant l'historique des commits et les branches main, feature-a, feature-b et feature-c.

## Historique et manipulations

Le TP présente :
- une fusion Fast-forward ;
- une fusion forcée avec --no-ff ;
- un conflit entre main et feature-c ;
- la résolution du conflit et la vérification de l'historique.

Le journal décrit également les difficultés rencontrées pendant les manipulations et les solutions appliquées.

## Récupérer le dépôt Git complet

Pour reconstruire le dépôt à partir du bundle :

git clone merge-lab.bundle merge-lab
cd merge-lab
git branch -a
git log --oneline --graph --all
