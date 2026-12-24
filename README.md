# spring-boot-smart-car-Engine
A Spring Boot console application (springboot02) demonstrating Dependency Injection (@Autowired), custom @Bean configuration, and externalized properties (@Value &amp; Environment) using a Smart Car and Engine startup scenario.

# Smart Car & Engine — Spring Boot DI Demo (`springboot02`)

A beginner-friendly **Spring Boot** project demonstrating Inversion of Control (IoC), Dependency Injection, Java-based `@Bean` configuration, and reading properties from `application.properties` using both `@Value` and `Environment`.

The application wires an `Engine` bean into a `Car` component (`Smart-CAR`) and checks the fuel type to decide whether to start in Eco Mode (Electric) or Standard Mode!

## 🛠️ Tech Stack
- **Java:** 17
- **Spring Boot:** 4.0.9
- **Build Tool:** Maven
- **Dependencies:** `spring-boot-starter`, `spring-boot-starter-test`

## How to Run
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Utkarsh-FSD/spring-boot-smart-car-Engine.git](https://github.com/Utkarsh-FSD/spring-boot-smart-car-Engine.git)  

   
## 📂 Project Structure
```text
springboot02/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   ├── com/
        │   │   └── SmartCarApplication.java   # Main class & @Bean definition for Engine
        │   └── com/component/
        │       ├── Engine.java                # POJO representing the car's engine
        │       └── Car.java                   # @Component("Smart-CAR") with startup logic
        └── resources/
            └── application.properties         # Externalized Car & Engine configuration
