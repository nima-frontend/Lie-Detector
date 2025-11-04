# LieDetectionByJava

A Java-based command-line tool for analyzing text for potential deception indicators based on behavioral and linguistic cues.

## Features

- Load and analyze deception indicators from configurable rules
- Score text against multiple behavioral and linguistic patterns
- Real-time analysis with interactive CLI
- Extensible rule system via JSON configuration
- Built-in fallback to default rules
- Robust error handling and validation

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Building

Build with Maven:

```bash
mvn clean package
```

## Running

Run the CLI (jar created in target):

```bash
java -cp target/liedetection-1.0-SNAPSHOT.jar com.example.liedetection.LieRuleManager
```
## Automatic build & run

Simply type:

```bash
./compile-run.sh
```
## Commands

- `--list` or `-l` — List all available rules and exit
- `clear` — Clear the screen
- `quit` or `exit` — Exit the program
- Any other input will be analyzed against the rules

## Configuration

Rules are loaded from `src/main/resources/rules.json`. Each rule consists of:
- `id`: Unique identifier
- `name`: Description of the deception indicator
- `keywords`: Array of words/phrases and their weights

Example rule:
```json
{
  "id": 1,
  "name": "Avoiding eye contact when normally comfortable",
  "keywords": [
    {"word": "avoid", "weight": 1.0},
    {"word": "eye contact", "weight": 0.8}
  ]
}
```

## Development

The project uses:
- Java 17
- Maven for dependency management and building
- Jackson for JSON processing
- JUnit 5 for testing
- SLF4J/Logback for logging

## License

This project is licensed under the MIT License - see the LICENSE file for details
