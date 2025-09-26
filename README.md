# Checkout Test — Spring Boot Backend

A minimal Spring Boot service that calculates checkout totals given scanned items and pricing rules.  
Pairs with the Next.js frontend (`checkout-test-fe`).

## Tech
- Java 21 (works with 17 as well)
- Spring Boot 3.3.x
- Gradle (Groovy DSL)
- JUnit 5

## Getting Started

### Prereqs
- JDK 21 installed and selected in IDE/Gradle
- Gradle Wrapper is included (`./gradlew`)

### Run tests
```bash
./gradlew clean test
