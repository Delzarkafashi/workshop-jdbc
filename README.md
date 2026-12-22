# Steg 3: Lägg till en bok och sök efter den

En enkel Java-workshop med PostgreSQL och JDBC:

- `steg-1`: Läs alla böcker med `Statement`.
- `steg-2`: Sök efter författare med `PreparedStatement`.
- `steg-3`: Lägg till en bok med `INSERT` och sök sedan efter den.

Databasuppgifterna hämtas från `.env`, och alla databasresurser stängs med `try-with-resources`.

## Kom igång

**Varje körning av `MainApp` sparar en ny bok i databasen.** Programmet lägger till
*Domain-Driven Design* av Eric Evans och skriver sedan ut böcker av Eric Evans.
Om du kör flera gånger kan samma bok visas flera gånger med olika ID.

1. Använd Java 21 och Maven. För Run i VS Code behövs Java-tilläggen.
2. Ha PostgreSQL igång med databasen `workshop_db` och tabellen `books` från den tidigare workshopen.
3. Kopiera `.env.example` till `.env` i projektroten och fyll i ditt eget lösenord.
4. Öppna projektroten i VS Code och välj **Run** ovanför `main` i `MainApp.java`.

Du kan kontrollera kompileringen med `mvn compile` utan att lägga till någon bok.
`SimpleJdbcReader` från steg 1 finns kvar för att bara läsa alla böcker.

## Så fungerar insättningen

1. `MainApp` skapar ett `BookRepositoryJdbc` och anropar `addBook` med fyra värden.
2. Metoden förbereder `INSERT INTO books (title, author, category, published_year) VALUES (?, ?, ?, ?)`.
3. `setString(1, title)`, `setString(2, author)` och `setString(3, category)` binder textvärdena.
4. `setInt(4, year)` binder utgivningsåret som ett heltal.
5. `executeUpdate()` kör insättningen. Anslutningen använder automatisk commit, så boken sparas direkt.
6. `MainApp` anropar sedan `findBooksByAuthor("Eric Evans")` för att läsa tillbaka böckerna.

Du ska se `Boken har lagts till.`, följt av sökresultatet med *Domain-Driven Design*.
Databasens sekvens bestämmer bokens ID, så ID-värdet kan variera.

## Så fungerar sökningen

1. `MainApp` skapar ett `BookRepositoryJdbc` och anropar `findBooksByAuthor`.
2. Metoden skapar en anslutning och förbereder SQL-frågan `WHERE author LIKE ?`.
3. `setString(1, "%" + authorName + "%")` binder sökvärdet till den första parametern.
4. `executeQuery()` hämtar resultatet, och `while (rs.next())` läser en bok i taget.

Ändra argumentet till `findBooksByAuthor` om du vill söka på en annan författare.
Utan träffar visas bara rubriken. `LIKE` skiljer på stora och små bokstäver;
`%` matchar valfri text och `_` matchar ett tecken.

SQL-mallen är fast och sökvärdet skickas som en parameter, så användarens text
behandlas som data i stället för SQL-kod.

`.env` innehåller lokala databasuppgifter och ska inte checkas in i Git.
