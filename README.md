# Steg 2: PreparedStatement och BookRepositoryJdbc

En enkel Java-workshop med PostgreSQL och JDBC. Steg 1 finns på branchen `steg-1`.
På branchen `steg-2` samlar vi databaslogiken i `BookRepositoryJdbc` och använder
`PreparedStatement` för att skicka parametrar till SQL-frågor.

Databasuppgifterna hämtas från `.env`, och alla databasresurser stängs med `try-with-resources`.

## Kom igång

1. Använd Java 21 och Maven. För Run i VS Code behövs Java-tilläggen.
2. Ha PostgreSQL igång med databasen `workshop_db` och tabellen `books` från den tidigare workshopen.
3. Kopiera `.env.example` till `.env` i projektroten och fyll i ditt eget lösenord.
4. Öppna projektroten i VS Code och välj **Run** ovanför `main` i `MainApp.java`.

Programmet söker efter böcker av Robert C. Martin och skriver ut ID, titel och författare.
Ändra standardnamnet i `MainApp` om du vill söka efter en annan författare.
Du kan kontrollera kompileringen med `mvn compile`. `SimpleJdbcReader` från steg 1 finns kvar.

## Så fungerar sökningen

1. `MainApp` skapar ett `BookRepositoryJdbc` och anropar `findBooksByAuthor`.
2. Metoden skapar en anslutning och förbereder SQL-frågan `WHERE author LIKE ?`.
3. `setString(1, "%" + authorName + "%")` binder sökvärdet till den första parametern.
4. `executeQuery()` hämtar resultatet, och `while (rs.next())` läser en bok i taget.

Prova att söka på `Robert C. Martin`, `Martin` och ett namn som saknas.
Utan träffar visas bara rubriken. `LIKE` skiljer på stora och små bokstäver;
`%` matchar valfri text och `_` matchar ett tecken.

SQL-mallen är fast och sökvärdet skickas som en parameter, så användarens text
behandlas som data i stället för SQL-kod.

## Lägga till en bok

`addBook` använder en parametriserad `INSERT` och `executeUpdate()`.
Metoden finns med som nästa övning, men anropas inte när du kör `MainApp`.
Följande anrop sparar en ny bok om du lägger in det i `main`:

```java
repo.addBook("Domain-Driven Design", "Eric Evans", "Arkitektur", 2003);
```

Varje körning av anropet gör en ny insättning.

`.env` innehåller lokala databasuppgifter och ska inte checkas in i Git.
