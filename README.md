# Petri Lab: Grow Your First Colony

## 1. What the program does

This project simulates a small colony of microbes in a Petri dish using Java. Each microbe has energy, size, species, and generation. Microbes can eat, use energy, divide, and die. The PetriDish class stores microbes in an array and controls the simulation step by step.

## 2. How to compile and run

Requirements: Java 17 or newer.

Compile:
```bash
javac -d out src/*.java
```

Run the main program:
```bash
java -cp out Main
```

Run the tests:
```bash
java -cp out PetriTests
```

## 3. Screenshots

### Main program output
![Main output](docs/screenshots/main-output.png)

### Tests output
![Tests output](docs/screenshots/tests-output.png)

## 4. Questions and bug

### Why are there no setters for species, energy, and generation?
These values are controlled by the program's rules. Changing them directly could make the microbe's state incorrect. Energy changes through eating, metabolism, and division.

### Why does tick() save before?
The variable `before` stores the number of microbes that existed at the start of the tick. This ensures that new daughter microbes do not live or divide during the same tick in which they are created.

### One bug and how it was fixed
At first, the program did not compile because some Java file names did not match the public class names. I fixed this by renaming main.java to Main.java and microbe.java to Microbe.java. After that, the program compiled successfully.

## 5. AI use

I used ChatGPT to understand Java concepts, review assignment requirements, and help identify errors. I used it for explanations and guidance while working on the Microbe, PetriDish, Main, PetriTests, and project documentation. I reviewed and tested the code myself.

## Project structure

The project contains four Java files: Microbe, PetriDish, Main, and PetriTests. The documentation folder contains the UML class diagram and program screenshots.

## Test results

All 24 tests passed successfully. No test failures were found.
