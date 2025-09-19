# Tic-Tac-Toe
A command-line Tic-Tac-Toe game written in Java.


## Features
- Human vs Human or Human vs **Bot**
- UML diagrams demonstrating clean OO design (under ./docs)
- Ant build with targets for compile, test, run, jar, clean

## Build & Run
**Via Ant:**
Make sure you have Java (JDK) and Apache Ant installed.

```bash
# compile & run
ant compile
ant run

# create a runnable JAR in build/dist/
ant jar

# clean build artifacts
ant clean

# run tests
ant test
```

**Without Ant:**
```bash
# from project root
javac -d build/classes src/*.java
java -cp build/classes Main
```

