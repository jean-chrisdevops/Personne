# Projets Java Personne

Ce dépôt contient une application simple pour démontrer la différence de comportement entre une variable de classe (`static`) et une variable d'objet (`instance`) :

## Fonctionnement
- La classe `Personne` possède deux compteurs.
- `nbInstances` (statique) compte le nombre total d'objets créés.
- `nbLocal` (non statique) est propre à chaque objet.

## Résultat attendu
Lors de l'exécution, le programme affiche `(1,4)`.
- `1` représente l'incrémentation unique au sein de l'objet `personne4`.
- `4` représente le cumul des appels au constructeur partagé par la classe.