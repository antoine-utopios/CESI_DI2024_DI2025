# Exercice #1 - TDD du Pendu

## Objectifs

Appréhender le fonctionnement de la méthode Test Driven Development dans le cadre de la réalisation d'une application de type API

## Sujet

Réaliser une application du jeu du Pendu: 

Les règles du pendu ainsi que leur mise en place se feront comme tel:
* Le jeu du pendu devra permettre uniquement 7 erreurs de recherche d'une lettre
* Le mot à découvrir sera stocké dans une variable `wordToGuess`
* Le mot en court de découverte sera stocké dans une variable `mask`
* Les lettres déjà tentées par l'utilisateur seront stockées dans un listing des lettres nommé `attempts` 

Cette application devra utiliser au minimum:
  * `HangmanGameController` => Cette classe servira à traiter les requêtes HTTP
    * `GET /api/hangman` => Récupérer le masque, le nombre de vies restantes ainsi que les lettres déjà tentées par l'utilisateur
    * `POST /api/hangman` => Demander la vérification d'une lettre dans la logique de l'application (ajout à la liste des lettres tentées, réduction éventuelle du nombre de vies ainsi que modification du masque le cas échéant)
  * `HangmanGameService` => Cette classe servira à permettre la réalisation du jeu du pendu
    * `testChar(char letter)`: Servira à vérifier la présence au sein du mot à découvrir de la lettre fournie. Cette méthode devra modifier le nombre de vies restantes ainsi que les lettres déjà tentées par l'utilisateur en fonction
    * `testWin()`: Servira à vérifier la condition de victoire de l'utilisateur, à savoir ne pas avoir dépensé toutes ses vies ainsi que d'avoir entièrement découvert le masque
  * `WordGeneratorService` => Cette classe servira à générer des mots aléatoires pour les différentes parties du pendu
    * `generateWord()`: Cette méthode retournera une chaine de caractère correspondant à l'un des mots stockés dans la mémoire (sous la forme d'une variable constante)

Afin de vérifier le bon respect de la méthode de développement en Test Driven Development, le stagiaire devra fourni un repository Git contenant au minimum:
* Un commit initial de génération de projet
* Un commit d'écriture de la signature des méthodes (potentiellement dans des interfaces)
* Un commit contenant l'ensemble des tests
* Un commit de réalisation de l'implémentation des méthodes dans la classe finale