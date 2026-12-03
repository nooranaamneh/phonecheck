# PhoneCheck - Contact Management System

**Students:**
- Noora Na'amneh - 1230612
- Maysan Safi - 1231420

A web application to validate phone numbers and manage contacts.
Built with Spring Boot, MySQL, and the Numverify API.

## Features
- Validate phone numbers using the Numverify API
- Save only valid numbers to a MySQL database
- View, search, and delete saved contacts
- Dashboard with statistics (total contacts, valid numbers, countries)

## Technologies
- Backend: Java 17, Spring Boot, Spring Data JPA, Gradle
- Database: MySQL
- Frontend: HTML, CSS, JavaScript
- External API: Numverify

## REST Endpoints
| GET | `/api/phones/validate?number=...&name=...` | Validate a number and save it if valid |
| GET | `/api/phones` | Get all saved contacts |
| DELETE | `/api/phones/{id}` | Delete a contact |
