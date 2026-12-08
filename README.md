# VoltLog ⚡

VoltLog is a small local-first web app for recording electric-vehicle charge sessions and trips. It helps a student see how Spring Boot connects Java classes, HTML forms, validation, and a database in a practical project.

## MVP features

- Record a charge date, location, AC/DC charger type, energy, cost, and optional battery percentages.
- Record trip distance, energy used, and optional notes.
- See totals and averages on a dashboard.
- Export the saved records as CSV.
- Store data in a local H2 database file beside the project (database files are excluded from Git).

VoltLog does not create an account or send trip data to a third-party service. Bootstrap styling is loaded from jsDelivr, so the page still works without internet but will look plain if the CSS has not been cached.

## Requirements

- Java 17 or newer
- Maven 3.6 or newer

## Run it

From the project directory:

```bash
mvn spring-boot:run
```

Then visit <http://localhost:8080>.

To build the jar:

```bash
mvn clean package
```

## How the code fits together

- `model/` contains the two database records and the AC/DC enum.
- `repository/` provides Spring Data JPA access to each record.
- `controller/` handles browser routes and form submissions.
- `service/DashboardService.java` computes the dashboard values from saved records.
- `templates/` contains the Thymeleaf pages rendered by Spring MVC.
- `application.properties` points H2 at the local `voltlog-db` database file beside the project.

The dashboard's charging-cost-per-km number divides all recorded charge costs by all recorded trip distance. It is a rough summary for the same logging period, not a per-trip cost attribution. Energy consumption is calculated from the energy you enter for trips.

## Suggested demo

1. Start the app and open the dashboard.
2. Add a charge and a trip using sample values.
3. Show how the dashboard totals update.
4. Export CSV and inspect the downloaded file.
5. Explain how a controller saves a validated form through a repository.

## License

This project is for learning. Add a license if you plan to distribute it.
