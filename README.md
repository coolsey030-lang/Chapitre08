# Chapitre 08 : TD Tests Unitaires (Java / JUnit 5)

Ce projet est issu du **Chapitre 08 (UE Projet Informatique II)** et met en œuvre les concepts de **développement piloté par les tests (TDD - Test Driven Development)** et de tests unitaires en Java en utilisant **JUnit 5** et **AssertJ**.

L'application simule une bibliothèque de livres (`Book` et `BookShelf`) avec des fonctionnalités d'ajout, de tri et de regroupement de livres.

---

## 🛠️ Stack Technique

- **Langage :** Java (JDK 24 ou supérieur)
- **Framework de Test :** JUnit 5 (Jupiter)
- **Bibliothèque d'Assertions :** AssertJ Core (v3.27.7)
- **IDE recommandé :** IntelliJ IDEA

---

## 📁 Structure du Projet

Le code source se trouve dans le package `bookstoread` sous le répertoire `src/bookstoread` :

- [Book.java](file:///c:/Users/Administrator/IdeaProjects/Chapitre08/src/bookstoread/Book.java) : Représente l'entité Livre.
- [BookShelf.java](file:///c:/Users/Administrator/IdeaProjects/Chapitre08/src/bookstoread/BookShelf.java) : Gère une collection de livres (l'étagère).
- [BookShelfSpec.java](file:///c:/Users/Administrator/IdeaProjects/Chapitre08/src/bookstoread/BookShelfSpec.java) : Contient la suite de tests unitaires validant le comportement de la classe `BookShelf`.

---

## 📖 Description des Classes

### 1. `Book` (Livre)
La classe [Book.java](file:///c:/Users/Administrator/IdeaProjects/Chapitre08/src/bookstoread/Book.java) modélise un livre individuel.
- **Attributs :**
  - `title` (String) : Le titre du livre.
  - `author` (String) : L'auteur du livre.
  - `publishedOn` (LocalDate) : La date de publication du livre.
- **Fonctionnalités clés :**
  - Implémente l'interface `Comparable<Book>` pour permettre un tri naturel basé sur le titre du livre par ordre lexicographique.
  - Redéfinit `toString()` pour un affichage lisible lors du débogage.

```java
public class Book implements Comparable<Book> {
    private final String title;
    private final String author;
    private final LocalDate publishedOn;
    
    // ... constructeur, getters, compareTo, toString ...
}
```

### 2. `BookShelf` (Étagère de Livres)
La classe [BookShelf.java](file:///c:/Users/Administrator/IdeaProjects/Chapitre08/src/bookstoread/BookShelf.java) gère un ensemble de livres stockés dans une liste.
- **Méthodes principales :**
  - `books()` : Retourne une vue non modifiable (`Collections.unmodifiableList`) de la liste des livres afin de préserver l'encapsulation et empêcher les clients de modifier directement la collection.
  - `add(Book...)` : Permet d'ajouter un ou plusieurs livres (utilisation de varargs).
  - `arrange()` : Trie les livres selon leur ordre naturel (par titre).
  - `arrange(Comparator<Book>)` : Trie les livres selon un comparateur fourni par l'utilisateur (par exemple, par ordre inverse des titres).
  - `groupByPublicationYear()` : Regroupe les livres par année de publication (`java.time.Year`).
  - `groupBy(Function<Book, K>)` : Méthode générique permettant de regrouper les livres selon n'importe quel critère défini par une fonction (par exemple, par auteur).

```java
public class BookShelf {
    private final List<Book> books = new ArrayList<>();

    public List<Book> books() { ... }
    public void add(Book... booksToAdd) { ... }
    public List<Book> arrange() { ... }
    public List<Book> arrange(Comparator<Book> criteria) { ... }
    public Map<Year, List<Book>> groupByPublicationYear() { ... }
    public <K> Map<K, List<Book>> groupBy(Function<Book, K> fx) { ... }
}
```

### 3. `BookShelfSpec` (Tests Unitaires)
La classe de spécification [BookShelfSpec.java](file:///c:/Users/Administrator/IdeaProjects/Chapitre08/src/bookstoread/BookShelfSpec.java) contient les tests unitaires JUnit 5 pour valider le bon fonctionnement de l'étagère de livres. Elle valide les scénarios suivants :
- L'étagère doit être vide à l'initialisation.
- L'ajout de livres met correctement à jour l'étagère.
- L'appel de `add()` sans argument ne modifie pas l'étagère (comportement robuste).
- La liste retournée par `books()` est bien immuable (lève une `UnsupportedOperationException` si un client tente d'y ajouter un livre).
- Le tri automatique fonctionne par ordre alphabétique des titres.
- L'étagère conserve l'ordre d'insertion d'origine même après l'appel de la méthode de tri `arrange()` (pas d'effet de bord sur la liste principale).
- Le tri personnalisé fonctionne correctement (ex: tri inverse).
- Le regroupement par année de publication fonctionne.
- Le regroupement par critères personnalisés (ex: par auteur) fonctionne.

---

## 🚀 Comment exécuter les tests ?

### Via IntelliJ IDEA
1. Ouvrez le projet dans IntelliJ.
2. Faites un clic droit sur la classe [BookShelfSpec.java](file:///c:/Users/Administrator/IdeaProjects/Chapitre08/src/bookstoread/BookShelfSpec.java).
3. Sélectionnez **Run 'BookShelfSpec'**.
4. Les résultats des assertions JUnit s'afficheront dans le panneau de test d'IntelliJ.

### Dépendances requises
Les fichiers JAR nécessaires sont situés dans le dossier [lib/](file:///c:/Users/Administrator/IdeaProjects/Chapitre08/lib) :
- `junit-jupiter-api` et `junit-jupiter-engine` pour le cycle de vie JUnit.
- `opentest4j` et `apiguardian-api` pour les APIs de test.
- Le fichier `assertj-core-3.27.7.jar` (référencé dans la configuration de bibliothèque d'IntelliJ) pour les assertions fluides comme `assertThat`.
