# Problèmes rencontrés pendant le TP 3

## 1. Le projet ne compile plus après le renommage de la classe REST

Question posée : le build échoue avec le message
« class RestConfiguration is public, should be declared in a file named RestConfiguration.java ».
Dans l'arborescence, HelloApplication.java et RestConfiguration sont en rouge.

Réponse reçue : la classe RestConfiguration était encore dans le fichier HelloApplication.java.
En Java, une classe publique doit porter le même nom que son fichier.
Il fallait renommer le fichier avec Refactor, Rename, pour obtenir RestConfiguration.java.

Ce que j'ai appris : copier une classe ne suffit pas. Si je change le nom de la classe,
je dois aussi changer le nom du fichier, sinon le compilateur refuse le projet.