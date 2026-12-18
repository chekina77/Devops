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

## Vérification finale

- La branche locale main suit origin/TP5.
- Le dernier commit local est 6117e7b.
- Le dernier commit distant est également 6117e7b.
- git status indique que la branche est à jour.
- Le répertoire de travail est propre.

### Commandes de vérification

git log --oneline -5
git ls-remote origin refs/heads/TP5
git status

### Résultat du push final

Le commit 6117e7b a été envoyé avec succès sur la branche distante TP5.

## Difficultés rencontrées et solutions apportées

Au cours de ce TP, j'ai rencontré plusieurs difficultés lors de la manipulation des dépôts et des branches Git.

1. **Premier push impossible :** lors de la première tentative, Git a affiché `src refspec main does not match any`. J'ai compris que le dépôt ne contenait pas encore de commit. J'ai créé le fichier README, effectué un premier commit, puis relancé le push.

2. **Fichier journal inexistant :** Git a signalé que `journal.md` était introuvable. J'ai créé ce fichier avant de poursuivre.

3. **Différence entre les branches locales et distantes :** ma branche locale s'appelle `main`, tandis que la branche distante utilisée pour le TP s'appelle `TP5`. J'ai utilisé `git push origin HEAD:TP5` pour envoyer mes commits sur la bonne branche.

4. **Push refusé (non-fast-forward) :** après une modification effectuée directement sur GitHub, mon push a été refusé car le dépôt distant contenait un commit plus récent. J'ai utilisé `git pull --rebase origin TP5`, puis relancé le push avec succès.

5. **Compréhension de git fetch :** j'ai appris que `git fetch` récupère les modifications distantes sans les intégrer automatiquement dans ma branche locale, contrairement à `git pull`.

6. **Configuration des remotes :** j'ai configuré deux connexions au même dépôt GitHub, `origin` en HTTPS et `ssh-origin` en SSH. J'ai vérifié leur configuration avec `git remote -v`.

Ces difficultés m'ont permis de mieux comprendre la synchronisation entre les dépôts locaux et distants, le suivi des branches et la gestion des modifications effectuées directement sur GitHub.
