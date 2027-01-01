# RIKSDO Realty CRM
A phone-friendly starter CRM for real-estate enquiries and manual follow-ups.

## Features
- Add and view customer enquiries
- Track status, budget, property type, location and next follow-up date
- Dashboard counts and overdue follow-up list
- WhatsApp click-to-chat only when consent is recorded; a person reviews and sends each message

## Run locally
Requires Java 17 and Maven:
`mvn spring-boot:run`
Open http://localhost:8080

## Deploy
Connect this repository to Render as a Web Service. Use Docker or a Maven build with:
- Build: `./mvnw clean package` (add Maven Wrapper if needed) or `mvn clean package`
- Start: `java -jar target/riksdo-realty-crm-0.1.0.jar`
Set `PORT` if required. For persistent production data, configure PostgreSQL with JDBC URL in `DATABASE_URL`, plus `DB_USERNAME` and `DB_PASSWORD`. The default H2 file is suitable only for a demo and may not persist on ephemeral hosting.

## API
- GET/POST /api/leads
- GET /api/leads/{id}
- PUT /api/leads/{id}
- DELETE /api/leads/{id}
- GET /api/leads/due
- GET /api/leads/summary

## Before using real customer data
This is an early MVP, not production-secure. Add authentication, agency/agent role isolation, HTTPS, backups, audit logs, input/rate protections and a privacy notice before onboarding real agencies. Never store sensitive identity or payment data. Obtain clear WhatsApp consent and follow applicable WhatsApp policies. No messages are sent automatically.