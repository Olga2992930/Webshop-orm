# Webshop ORM

Det här är ett litet Java-program för att träna arbete med relationsdatabaser,
ORM och transaktioner. Programmet använder Spring Boot, Spring Data JPA och
Hibernate mot den befintliga PostgreSQL-databasen `webshop`.

Programmet kan:

- visa en kunds beställningar och totalbeloppet för varje beställning;
- skapa en ny beställning med två produkter;
- minska lagersaldot i samma transaktion;
- visa SQL som Hibernate skickar till databasen.

## Förutsättningar

- Java 21
- PostgreSQL på `localhost:5432`
- databasen `webshop` med befintliga tabeller och testdata
- en databasanvändare med de rättigheter som programmet behöver

Hibernate får inte skapa eller ändra tabeller. Därför används:

```properties
spring.jpa.hibernate.ddl-auto=none
```

## Databasanslutning

Användarnamn och lösenord anges som miljövariabler:

```text
DB_USER=your_database_user
DB_PASSWORD=your_database_password
```

Använd en begränsad databasanvändare som bara har de rättigheter som behövs.
Filen `.env.example` innehåller ofarliga exempelvärden. Lägg aldrig ett riktigt
lösenord i Git, `application.properties` eller README.

I IntelliJ läggs variablerna till under:

```text
Run -> Edit Configurations -> Environment variables
```

## Mina beställningar

Lägg till följande under `Program arguments` i IntelliJ:

```text
--funktion=mina-bestallningar --kund-id=37149
```

Byt `37149` mot ett befintligt `kund_id`. Programmet visar kundens
beställningar med datum, status och summan av `antal * styckpris`.

## Ny beställning

Kontrollera först att kunden och de två produkterna finns och att produkterna
har tillräckligt lagersaldo. Lägg sedan till exempelvis:

```text
--funktion=ny-bestallning --kund-id=1 --produkt-1-id=1 --produkt-1-antal=1 --produkt-2-id=2 --produkt-2-antal=1
```

Byt värdena mot befintliga ID:n. Det måste vara två olika produkter och alla
antal måste vara positiva heltal.

Programmet gör allt i en transaktion:

1. skapar en rad i `bestallning`;
2. minskar `lagersaldo` för båda produkterna direkt i databasen;
3. skapar två rader i `bestallningsrad`;
4. gör rollback av allt om något misslyckas.

Om lagret inte räcker visas ett felmeddelande och inga ändringar sparas.

## Körning från PowerShell

Ange miljövariablerna i terminalen:

```powershell
$env:DB_USER = "your_database_user"
$env:DB_PASSWORD = "your_database_password"
```

Mina beställningar:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--funktion=mina-bestallningar --kund-id=37149"
```

Ny beställning:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--funktion=ny-bestallning --kund-id=1 --produkt-1-id=1 --produkt-1-antal=1 --produkt-2-id=2 --produkt-2-antal=1"
```

## Bygg projektet

På Windows:

```powershell
.\mvnw.cmd compile
```

Hibernate-SQL visas i konsolen. SQL-loggning och formatering är aktiverade i
`application.properties`.
