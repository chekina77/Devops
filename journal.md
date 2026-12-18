TP 05 Gestion des remotes Git

Étape 3  Prédiction
- Je prévoyais de voir [origin/main], qui désigne la branche distante suivie par ma branche locale.
- J'ai obtenu [origin/TP5], car j'utilise la branche TP5 de mon dépôt devops pour préserver main.

Étape 3 Sorties

git remote -v
origin  https://github.com/chekina77/devops.git (fetch)
origin  https://github.com/chekina77/devops.git (push)

 git branch -vv
* main 7b9fd4b [origin/TP5] Initialise le dépôt de démonstration du TP05


Étape 7  Prédiction

- Date et heure : [inscrire la date et l'heure affichées]
- Je prévois une avance rapide, car le commit effectué sur GitHub sera un descendant direct de mon dernier commit local.

 Résultat de git pull

- Git a effectué une avance rapide (Fast-forward).
- Le commit distant a été intégré sans conflit.
- Ma prédiction est correcte.

Sortie de git pull

Updating af3c475..978481a
Fast-forward
README.md | 1 +
1 file changed, 1 insertion(+)

 Étape 8  Prédiction

- Après `git fetch`, le nouveau commit sera visible sur `origin/TP5`.
- Il ne sera pas encore intégré dans ma branche locale `main`.

Résultat de git fetch

- Ma prédiction est correcte.
- Le nouveau commit est visible sur origin/TP5.
- Il n'est pas encore intégré dans ma branche locale main.

Graphe obtenu

497e5d6 (origin/TP5) Add second modification note to README
8b8d437 (HEAD -> main) Documente le résultat du git pull
978481a  Modification depuis git
af3c475  Ajoute le journal et le README du TP05
7b9fd4b  Initialise le dépôt de démonstration du TP05

## Étape 4 — Vérification des remotes

### git remote -v
origin  https://github.com/chekina77/devops.git (fetch)
origin  https://github.com/chekina77/devops.git (push)
ssh-origin  git@github.com:chekina77/devops.git (fetch)
ssh-origin  git@github.com:chekina77/devops.git (push)
