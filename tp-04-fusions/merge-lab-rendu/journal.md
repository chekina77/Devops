TP04 - Maîtriser les fusions
Dépôt : merge-lab
Date de réalisation : 18/12/2026

ÉTAPE 3 - PRÉDICTION AVANT FUSION

Date et heure : 18/12/2026 12:15:27

Prédiction :
Je m'attends à ce que Git effectue une avance rapide (Fast-forward), sans créer de commit de fusion.

ÉTAPE 4 - EXPLICATION DU FAST-FORWARD

Git n'a pas créé de commit de fusion car main était directement en avance sur feature-a : aucun commit divergent n'existait. Git a simplement déplacé le pointeur de main vers le dernier commit de feature-a.

ÉTAPE 5 - FUSION FORCÉE AVEC --no-ff

La branche feature-b a été créée depuis main. Un commit indépendant a ensuite été effectué sur chaque branche, provoquant leur divergence.

La commande git merge --no-ff feature-b a forcé la création d'un commit de fusion, même si une avance rapide aurait pu être possible dans une autre situation.

ÉTAPE 6 - VÉRIFICATION DU COMMIT DE FUSION

La commande git cat-file -p HEAD | grep parent a affiché deux lignes parent. Cela confirme que le commit de fusion possède deux parents.

ÉTAPE 7 - HISTORIQUE APRÈS LA FUSION DE FEATURE-B

*   85575ef (HEAD -> main) Merge branch 'feature-b'
|\
| * 1dc8600 (feature-b) Ajoute feature-b
* | 319d4f1 Ajoute un fichier
|/
* 4fe2060 (feature-a) Ajoute une ligne sur feature-a
* 52e03df Initialise le dépôt merge-lab

ÉTAPE 8 - PRÉPARATION DU CONFLIT

J'ai créé la branche feature-c depuis main. J'ai modifié la première ligne de fichier.txt sur feature-c, puis j'ai effectué une modification différente de cette même ligne sur main.

Les deux branches ont donc modifié la même partie du fichier, ce qui a provoqué un conflit lors de la fusion.

ÉTAPE 9 - CONFLIT PROVOQUÉ

Message affiché par Git :

Auto-merging fichier.txt
CONFLICT (content): Merge conflict in fichier.txt
Automatic merge failed; fix conflicts and then commit the result.

Contenu du fichier pendant le conflit :

<<<<<<< HEAD
Ligne 1 modifiée depuis main
=======
Ligne 1 modifiée depuis feature-c
>>>>>>> feature-c
Ligne 2 : Branche principale
Ligne 3 : TP04 DevOps
Ligne 4 : Ma Première modification sur feature-a

ÉTAPE 10 - RÉSOLUTION DU CONFLIT

J'ai résolu le conflit manuellement en choisissant une formulation combinant les modifications des deux branches.

J'ai ensuite utilisé git add fichier.txt pour indiquer à Git que le fichier était résolu, puis git commit pour terminer la fusion.

Une première tentative de résolution avait laissé des marqueurs de conflit dans le fichier. Je les ai repérés avec git grep, puis j'ai réécrit proprement fichier.txt.

Le commit 7469ab1 correspond à la fusion de main et feature-c.
Le commit 81af234, intitulé « Nettoie les marqueurs de conflit restants », enregistre la correction supplémentaire.

ÉTAPE 11 - VÉRIFICATION DE L'HISTORIQUE FINAL

Le commit 7469ab1 est un commit de fusion. Il possède deux parents :
- dab913d : modification effectuée sur main.
- 654d587 : modification effectuée sur feature-c.

La commande git log --oneline --graph --all permet de visualiser les deux branches et leur fusion.

DIFFICULTÉS RENCONTRÉES ET SOLUTIONS APPORTÉES

1. Confusion avec l'invite Git Bash

J'ai saisi « MINGW64 » comme une commande. Le terminal a répondu « command not found ». J'ai compris que MINGW64 fait partie de l'invite qui affiche l'environnement et le chemin courant ; il ne faut pas le saisir.

2. Conflit lors de la fusion de feature-c

La fusion de feature-c dans main a provoqué un conflit, car la ligne 1 de fichier.txt avait été modifiée différemment dans les deux branches. Git a affiché « Automatic merge failed; fix conflicts and then commit the result ». J'ai examiné le fichier pour identifier les deux versions proposées, puis j'ai choisi une formulation combinant les modifications.

3. Marqueurs de conflit restés dans le fichier

Après une première tentative de résolution, les marqueurs <<<<<<<, ======= et >>>>>>> étaient encore présents dans fichier.txt. Je l'ai réécrit proprement, puis j'ai créé le commit 81af234.

4. Avertissement sur les fins de ligne Windows

Lors de l'ajout de fichier.txt, Git a affiché « LF will be replaced by CRLF ». Cet avertissement concerne la conversion des fins de ligne entre les formats Unix et Windows. Il n'a pas empêché la création du commit.

5. Confusion entre l'invite et les commandes

J'ai appris à ne copier dans le terminal que les commandes indiquées, sans recopier le texte de l'invite Git Bash.

CONCLUSION

Ce TP m'a permis de comprendre les différences entre une fusion Fast-forward, une fusion avec --no-ff et une fusion avec conflit. J'ai également appris à examiner l'historique, à identifier les parents d'un commit de fusion et à résoudre manuellement un conflit.
