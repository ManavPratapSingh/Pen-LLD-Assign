# Low Level Pen Design

This project is a Low Level Design (LLD) implementation of a Pen module. It demonstrates the use of common design patterns such as Factory and Strategy to handle different pen types and their functionalities.

## Features

- **Different Pen Types**: Supports Gel Pen, Ball Pen, and Fountain Pen.
- **Factory Pattern**: Uses `PenFactory` to encapsulate the creation of different pen instances.
- **Interface Segregation**: Uses `IPen` and `Refillable` interfaces to define common behaviors and specific capabilities.
- **State Management**: Tracks the state of the pen (OPEN, CLOSE, NEW, EMPTY).
- **Refill Functionality**: Supports refilling for specific pen types (Gel and Fountain).

## Directory Structure

```text
src/main/java/com/manav/LLD/lowLevelPen/
├── LowLevelPenApplication.java       # Main entry point with test code
└── module/pen/
    ├── IPen.java                    # Common interface for all pens
    ├── Refillable.java              # Interface for refillable pens
    ├── PenFactory.java              # Factory for creating pens
    ├── BallPen.java                # Ball pen implementation
    ├── GelPen.java                 # Gel pen implementation
    ├── FountainPen.java            # Fountain pen implementation
    ├── PenType.java                # Enum for pen types
    └── PenState.java               # Enum for pen states
```

## How to Run

### Prerequisites

- Java 25
- Maven (or use included `mvnw.cmd`)

### Using Maven

Run the application as a Spring Boot application. The application includes test logic in the `CommandLineRunner` that will execute on startup.

```bash
./mvnw.cmd spring-boot:run
```

### Direct JAR Execution

1. Package the application:
   ```bash
   ./mvnw.cmd clean package -DskipTests
   ```
2. Run the JAR:
   ```bash
   java -jar target/low-level-pen-0.0.1-SNAPSHOT.jar
   ```

## Example Output

When running the application, you will see output similar to:

```text
--- Testing Pen Module ---

Testing Gel Pen:
Gel pen started
Gel pen writing: Hello from Gel Pen!
Gel pen closed

Testing Ball Pen:
Ball pen started
Ball pen writing: Hello from Ball Pen!
Ball pen closed

Testing Fountain Pen:
Fountain pen started
Fountain pen writing: Hello from Fountain Pen!
Fountain pen closed

Testing Refillable Logic:
Gel pen refilled
Fountain pen refilled

Testing Pen with EMPTY state:
Pen is empty
Pen is empty
Fountain pen closed

--- Pen Module Testing Completed ---
```

## Implementation Details

- **GelPen**: Implements `IPen` and `Refillable`.
- **BallPen**: Implements `IPen`. (Non-refillable in this implementation).
- **FountainPen**: Implements `IPen` and `Refillable`.
- **PenFactory**: Provides methods like `getPen(PenType)` and `getPenWithState(PenType, PenState)`.
