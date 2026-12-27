# Un devoir de maths avec Spring Data JPA

Un petit projet pour comprendre comment enregistrer des données liées entre elles avec Spring Data JPA.

À chaque lancement, le programme ajoute une étudiante et une matière dans MySQL, puis crée un devoir qui les relie. Il affiche ensuite l’identifiant du devoir dans la console.

## Lancer le projet

Il faut Java 17, Maven et un serveur MySQL en marche.

Par défaut, l’application se connecte à MySQL sur `localhost:3307` avec le compte `root` sans mot de passe. Si ta configuration est différente, tu peux définir les variables d’environnement `MYSQL_HOST`, `MYSQL_PORT`, `MYSQL_USER` et `MYSQL_PASSWORD`.

Depuis la racine du projet, lance cette commande dans un terminal.

```sh
mvn spring-boot:run
```

La base `study_demo` est créée au premier lancement si le compte MySQL en a les droits.
