# Steg 1: Läs böcker med JDBC

En enkel Java-applikation som läser böcker från PostgreSQL med JDBC.
Databasuppgifterna hämtas från `.env`, och resurserna stängs med `try-with-resources`.

## Kom igång

1. Använd Java 21 och Maven. För Run i VS Code behövs Java-tilläggen.
2. Ha PostgreSQL igång med databasen `workshop_db` och tabellen `books` från den tidigare workshopen.
3. Kopiera `.env.example` till `.env` i projektroten och fyll i ditt eget lösenord.
4. Öppna projektroten i VS Code och välj **Run** ovanför `main` i `SimpleJdbcReader.java`.

Programmet skriver ut böckernas ID, titel och författare. Det ändrar inga data.
Du kan kontrollera kompileringen med `mvn compile`.

`.env` innehåller lokala databasuppgifter och ska inte checkas in i Git.
