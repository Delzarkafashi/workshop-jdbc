# Steg 5: Uppdatera en boktitel med UPDATE

Detta är en extraövning efter egenkontrollen i det ursprungliga workshopdokumentet.
`MainApp` frågar efter en boks ID och en ny titel och uppdaterar den valda boken.

## Workshopens brancher

- `steg-1`: Läs alla böcker med `Statement`.
- `steg-2`: Sök efter författare med `PreparedStatement`.
- `steg-3`: Lägg till en bok med `INSERT` och sök sedan efter den.
- `steg-4`: Egenkontroll av workshopens JDBC-kod.
- `steg-5`: Uppdatera en vald boktitel med `UPDATE`.

## Kom igång

1. Använd Java 21 och Maven. För Run i VS Code behövs Java-tilläggen.
2. Ha PostgreSQL igång med databasen `workshop_db` och tabellen `books` från den tidigare workshopen.
3. Kopiera `.env.example` till `.env` i projektroten och fyll i ditt eget lösenord.
4. Öppna projektroten i VS Code.

Databasuppgifterna läses från `.env`, och resurserna stängs med `try-with-resources`.
`.env` ska inte checkas in i Git.

## Testa i VS Code

1. Kör `SimpleJdbcReader` med **Run** för att se böckerna och deras ID.
2. Välj en bok vars titel du vill ändra och notera dess ID.
3. Kör `MainApp` med **Run**.
4. Skriv bokens ID i terminalen och tryck Enter.
5. Skriv den nya titeln och tryck Enter. Nu sparas titeländringen i databasen.
6. Kontrollera meddelandet `Titeln har uppdaterats till: ...`.
7. Kör `SimpleJdbcReader` igen för att se den nya titeln på samma bok.

## Så fungerar uppdateringen

`MainApp` validerar inmatningen och anropar `updateBookTitle(bookId, newTitle)`.
Metoden använder SQL-frågan:

```sql
UPDATE books SET title = ? WHERE book_id = ?
```

`setString(1, newTitle)` binder den nya titeln och `setInt(2, bookId)` binder bokens ID.
`WHERE` väljer vilken bok som ska uppdateras. `executeUpdate()` returnerar antalet
matchande rader: `1` för en befintlig bok och `0` om ID saknas.
Anslutningen använder automatisk commit, så ändringen sparas direkt.

Titeln skickas som en parameter och behandlas som data, även om den innehåller apostrofer.
Tidigare metoder för insättning och sökning finns kvar i `BookRepositoryJdbc`.

## Egenkontroll

- [ ] `mvn compile` avslutas med `BUILD SUCCESS`.
- [ ] Ett befintligt ID får den nya titeln och behåller sitt ID och sina övriga uppgifter.
- [ ] Antalet böcker är detsamma efter uppdateringen.
- [ ] Ett ID som saknas ger `Ingen bok hittades med ID: ...`.
- [ ] En titel med apostrof sparas korrekt.
- [ ] Ogiltiga ID och tomma titlar ger ett meddelande innan något SQL-anrop görs.
