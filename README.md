# RIKSDO Realty CRM — MVP 0.1

A mobile-friendly real-estate lead tracker built with Java 17, Spring Boot 3.5.7, Spring Data JPA, PostgreSQL/H2, and plain HTML/CSS/JavaScript.

## Features
- Admin login using HTTP Basic authentication
- Create and list customer leads
- Track property requirements, status, follow-up date, notes and WhatsApp consent
- Dashboard counts
- WhatsApp click-to-chat link (agent reviews and sends manually)
- Property API foundation
- H2 local database by default; PostgreSQL via environment variables

## Run locally
Requires Java 17 and Maven.

```bash
export APP_ADMIN_USERNAME=admin
export APP_ADMIN_PASSWORD='change-this-to-a-long-unique-password'
mvn spring-boot:run
```
Open `http://localhost:8080`. The browser asks for the username and password.

## Render deployment
Create a Render Web Service using the Docker runtime and this repository. Render will build using the included `Dockerfile`.

Set environment variables:
- `APP_ADMIN_USERNAME` — chosen admin username
- `APP_ADMIN_PASSWORD` — long unique password
- `DATABASE_URL` — JDBC PostgreSQL URL, for example `jdbc:postgresql://HOST/DB?sslmode=require`
- `DB_USERNAME` — database user
- `DB_PASSWORD` — database password

Render's managed PostgreSQL connection details and current plan limits should be checked before deployment. Free hosting/database availability can change; this project does not guarantee permanent free hosting.

## API
- `GET /api/leads`
- `POST /api/leads`
- `PUT /api/leads/{id}`
- `DELETE /api/leads/{id}`
- `GET /api/leads/summary`
- `GET /api/leads/due?date=2027-01-01`
- `GET /api/properties`
- `POST /api/properties`
- `PUT /api/properties/{id}`
- `DELETE /api/properties/{id}`
- `GET /actuator/health` (public health check)

## Sample lead JSON
```json
{
  "customerName": "Rahul Kumar",
  "phone": "919876543210",
  "preferredLocation": "Miyapur, Hyderabad",
  "propertyType": "2BHK Apartment",
  "budget": "₹55 lakh",
  "purpose": "Residential",
  "status": "NEW",
  "nextFollowUp": "2027-01-03",
  "notes": "Wants a site visit on Saturday",
  "consentToWhatsapp": true
}
```

## Important limitations
- This is an MVP starter, not yet production-ready for multiple agencies.
- WhatsApp messages are not sent automatically. The agent opens WhatsApp and sends the message manually.
- Authentication is one shared admin account for this first version. Add per-agent users, role permissions, audit logs, backups, rate limits and stronger operational controls before handling real customer data at scale.
- Do not use real customer data in the demo. Use only fictional sample records until access controls and backups are configured.
