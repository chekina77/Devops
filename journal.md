 TP 02 — Zones Git

Étape 3 — État de départ

 Prédiction

README.md : untracked/untracked

 État réel

README.md : untracked/untracked

Git indique que README.md, pom.xml et src/ sont des fichiers non suivis (untracked).


 Étape 4 — README ajouté à l'index

Prédiction

README.md : staged/unmodified

 État réel

README.md : staged/unmodified

README.md est maintenant dans l'index, prêt à être commit.



Étape 5 README modifié sans refaire git add

Prédiction

README.md : staged/modified

État réel

README.md : staged/modified

 Observation

README.md apparaît deux fois :

dans « Changes to be committed »
 dans « Changes not staged for commit »

Cela signifie que la version présente dans l'index est différente de la version présente dans le répertoire de travail.



Étape 6 Premier commit

 Commande

git commit -m "Ajoute le README"

 État réel après le commit

README.md : modified

La modification faite après le premier `git add` n'a pas été incluse dans le commit.

Ce qui reste

README.md : modified
journal.md : untracked
pom.xml : untracked
src/ : untracked


Étape 7 — Deuxième commit

 Commandes

git add README.md

git commit -m "Complète le README"

État réel

README.md est maintenant versionné et propre.

Après le deuxième commit, il reste :

 journal.md : untracked
 pom.xml : untracked
 src/ : untracked



Étape 9  Comprendre git status -s

La première colonne indique l'état du fichier dans l'index.

La deuxième colonne indique l'état du fichier dans le répertoire de travail.

README.md : MM

première colonne M : le fichier est modifié dans l'index par rapport au dernier commit
 deuxième colonne M : le fichier est également modifié dans le répertoire de travail par rapport à l'index

pom.xml : A

 première colonne A : le fichier est ajouté à l'index

journal.md : ??

fichier non suivi par Git

src/ : ??

fichier non suivi par Git

Dans le cas général :

`A ` = ajouté à l'index
` M` = modifié dans le répertoire de travail
`AM` = ajouté à l'index puis modifié dans le répertoire de travail
 `??` = non suivi



Étape 10 — Retirer un fichier de l'index

Commande

git restore --staged pom.xml

Résultat

pom.xml est retiré de l'index sans être supprimé du répertoire de travail.

Il redevient non suivi (`??`).



Étape 11 — Historique Git

Nombre de commits

2

Identifiant court (7 caractères) du dernier commit

2367b5b

Historique complet

2367b5b (HEAD -> main) Complète le README

5255870 Ajoute le README
