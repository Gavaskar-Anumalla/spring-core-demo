# Spring Core Concepts – Hands-On Demo

A simple Maven project for learning the fundamentals of the **Spring Framework (Core / IoC Container)**. Each example lives in its own package (`ex1` – `ex7`) with a runnable `main` class, so you can explore one concept at a time.

## Tech Stack

| Component | Version |
|-----------|---------|
| Java | 21 |
| Build tool | Maven |
| Spring Context | 7.0.10 |
| Jakarta Annotation API | 3.0.0 (`@PostConstruct`, `@PreDestroy`) |

## Project Structure

```
Demo
├── pom.xml
└── src/main/java/com/learn/demo
    ├── ex1   # Bean creation with @Configuration / @Bean
    ├── ex2   # Bean names, @Primary, @Import, NoUniqueBeanDefinitionException
    ├── ex3   # @Component & lifecycle hooks
    ├── ex4   # Dependency Injection (manual & automatic wiring)
    ├── ex5   # @Primary vs @Qualifier
    ├── ex6   # Programmatic bean registration (BeanRegistrar)
    └── ex7   # Bean scopes, eager & lazy initialization
```

Each example follows the same layout:

```
exN
├── beans/      # Bean classes
├── config/     # @Configuration classes
└── ExampleN.java   # Main class (entry point)
```

## Examples

| # | Topic | Key Concepts | Main Class |
|---|-------|--------------|------------|
| 1 | Bean creation using Java config | `@Configuration`, `@Bean`, `AnnotationConfigApplicationContext`, retrieving beans from the context | `ex1.DemoMainClass` |
| 2 | Multiple beans of the same type | `NoUniqueBeanDefinitionException`, retrieving beans by name, custom/multiple bean names, `@Primary`, `@Import` | `ex2.Example2` |
| 3 | Stereotype annotations & lifecycle | `@Component`, `@ComponentScan`, `@PostConstruct`, `@PreDestroy` | `ex3.Example3` |
| 4 | Dependency Injection (wiring beans) | **Manual wiring:** method invocation & method parameter. **Automatic wiring:** field, setter and constructor injection with `@Autowired` | `ex4.Example4` |
| 5 | Resolving ambiguity in autowiring | `@Primary`, `@Qualifier` | `ex5.Example5` |
| 6 | Dynamic bean registration | `BeanRegistrar` interface, conditional/programmatic registration with `@Import` | `ex6.Example6` |
| 7 | Bean scopes & instantiation | `singleton` vs `prototype` scope, eager vs `@Lazy` initialization | `ex7.Example7` |

### Example Details

#### ex1 – Bean creation with `@Configuration` and `@Bean`
- Declares beans (`Vehicle`, `String`, `Integer`) inside a `@Configuration` class using `@Bean` methods.
- Creates an `AnnotationConfigApplicationContext` and retrieves beans from it.

#### ex2 – Bean names, `@Primary` and `@Import`
- Shows what happens when several beans of the same type exist and `getBean(Class)` is called (`NoUniqueBeanDefinitionException`).
- Retrieves beans by name, including beans with multiple aliases (`@Bean({"ferrariVehicle", "myFavoriteVehicle"})`).
- Uses `@Primary` to mark the default bean among several candidates.
- Uses `@Import` to pull `AppConfig` into `ProjectConfig`.

#### ex3 – `@Component` and lifecycle callbacks
- Registers beans through component scanning instead of `@Bean` methods.
- Demonstrates initialization and destruction callbacks: `@PostConstruct` runs after the bean is constructed and its dependencies are injected; `@PreDestroy` runs before the bean is removed when the context closes.

#### ex4 – Dependency Injection
- **Manual wiring** in `@Configuration` classes:
  - via *method parameter* (`person(Vehicle vehicle)`)
  - via *method invocation* (`person.setVehicle(vehicle())`, kept commented in the code for comparison)
- **Automatic wiring** with `@Autowired` in `Car` / `Engine`:
  - Constructor injection (recommended, used in the code)
  - Field injection and setter injection (shown commented out for comparison)

#### ex5 – `@Primary` and `@Qualifier`
- Two implementations of `NotificationService`: `EmailNotificationService` (marked `@Primary`) and `SMSNotificationService`.
- `NotificationController` uses `@Qualifier("smsNotificationService")` to override the `@Primary` default and inject a specific bean.

#### ex6 – Dynamic bean registration
- `MyBeanRegistrar` implements `BeanRegistrar` and registers beans programmatically at startup.
- A random number decides what gets registered: **even** → `Engine` + `Vehicle`, **odd** → `Bike`. Output varies from run to run.
- Wired into the context using `@Import`.

#### ex7 – Bean scopes and instantiation
- **Singleton** (default): one shared instance per container (`MyService`).
- **Prototype**: a new instance on every request (`UserSession`).
- **Eager vs. lazy**: singletons are created at startup by default; `@Lazy` defers creation until the bean is first requested.

## Prerequisites

- JDK 21 or later
- Maven 3.6+ (or use your IDE's built-in Maven support)

## Getting Started

```bash
# Clone the repository
git clone <your-repo-url>
cd Demo

# Compile
mvn clean compile
```

## Running the Examples

**From an IDE (IntelliJ IDEA):** open the project as a Maven project, then right-click the desired `ExampleN` class and choose **Run**.

**From the command line:**

```bash
# Example: run Example 2
mvn compile exec:java -Dexec.mainClass="com.learn.demo.ex2.Example2"
```

| Example | Main class |
|---------|-----------|
| ex1 | `com.learn.demo.ex1.DemoMainClass` |
| ex2 | `com.learn.demo.ex2.Example2` |
| ex3 | `com.learn.demo.ex3.Example3` |
| ex4 | `com.learn.demo.ex4.Example4` |
| ex5 | `com.learn.demo.ex5.Example5` |
| ex6 | `com.learn.demo.ex6.Example6` |
| ex7 | `com.learn.demo.ex7.Example7` |

> `exec:java` works without adding the plugin to `pom.xml` because Maven resolves it on demand.

## Suggested Learning Path

1. Run each example in order (`ex1` → `ex7`).
2. Read the comments in each `config` class and main class.
3. Experiment: uncomment the alternatives (e.g., field/setter injection in `ex4`, `getBean(Vehicle.class)` in `ex2`, `@Lazy` in `ex7`) and observe the console output.

## License

This project is for learning purposes. Feel free to use and modify it.