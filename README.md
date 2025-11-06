# Clean Code Args (Boolean Draft)

Boolean-only version of the argument parser from *Clean Code*. The repository is configured with Maven so you can compile and run the example application right away.

## Prerequisites
- Java 8 or newer
- Apache Maven 3.6+ (`mvn` on your path)

## Build
```bash
mvn clean compile
```

## Run
Run the sample application with a boolean `-l` (logging) flag:
```bash
mvn exec:java -Dexec.mainClass=com.objectmentor.app.CleanCodeArgsApplication -- -l
```
Omit `-l` to see the default `false` value.

## Next Steps
- Extend `Args` with support for numeric (`#`) and string (`*`) parameters from the book.
- Add unit tests as subsequent chapters introduce more behaviour.
