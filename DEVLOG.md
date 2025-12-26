this file is meant be a personal log for engineering progress

#### [2025-12-14] Infrastructure & Environment Setup
- Spring Boot Initialisation: Finalised project scaffolding using Maven and Spring Initializr.
- Containerisation: Configured docker-compose.yml to orchestrate the PostgreSQL environment.
- Persistence Layer: Successfully established a database connection via HikariCP (Connection Pooling). Confirmed connectivity through application logs.

#### [2025-12-17] Spring Core & Dependency Management
- Inversion of Control (IoC): Deep-dived into the mechanism of Dependency Injection (DI) and how Spring manages the Bean lifecycle.
- Metaprogramming: Researched how Spring leverages Java Reflection to scan annotations and wire components at runtime.
- Bootstrap Process: Analysed the SpringApplication.run() sequence and the initialisation of the Application Context.

#### [2025-12-25] Architectural Discovery
- System Design: Explored the relationship between the Ledger engine (Core) and higher-level applications (like Splitwise), focusing on how a clean Domain Layer allows for multi-service scalability.

#### [2025-12-26] Data Access Layer & Domain Modelling
- Layered Architecture: Initiated the Separation of Concerns (SoC) by splitting the "Account" domain into three distinct layers:
  - The Entity (Model): Defined Account.java as the blueprint for the physical database schema.
  - The Enum: Implemented AccountType.java to enforce domain constraints (Asset, Liability, etc.) and ensure type-safety.
  - The Repository Pattern: Created AccountRepository.java to abstract data access logic using Spring Data JPA.
