# Clean Code Args (Boolean + String Draft)

Boolean and string capable version of the argument parser from *Clean Code*. The repository is configured with Maven so you can compile and run the example application right away.

## Prerequisites
- Java 8 or newer
- Apache Maven 3.6+ (`mvn` on your path)

## Build
```bash
mvn clean compile
```

## Run
Run the sample application (compilation happens automatically) with a boolean `-l` (logging) flag and a string `-d` (directory) parameter:
```bash
mvn compile exec:java -Dexec.mainClass=com.objectmentor.app.CleanCodeArgsApplication -Dexec.args='-l -d /tmp/logs'
```
Omit `-l` or `-d` to see the default `false` and empty string values respectively.

> Tip: When using shells such as zsh, pass application arguments via `-Dexec.args='...'` as shown. Supplying `-- -l -d /tmp/logs` after the Maven command can cause Maven to treat `-l` as a lifecycle phase.

## Next Steps
- Extend `Args` with support for numeric (`#`) parameters from the book.
- Add unit tests as subsequent chapters introduce more behaviour.
