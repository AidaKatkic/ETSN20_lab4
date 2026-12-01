# ETSN20 Lab 4 – String Search

A simple Java program inspired by the Linux grep command.
The program searches a text file and prints all lines containing
a specified pattern.

## 1. Requirements

- Java JDK
- Terminal or VS Code

Verify that Java is installed:

```bash
java -version
javac -version
```

## 2. Compile the program

Open the terminal in VS Code and make sure you are in the
project directory containing Search.java and demo.txt.

Compile the program:

```bash
javac Search.java
```

This generates a Search.class file.

## 3. Run the program

Command syntax:

```bash
java Search [-i] <pattern> <file>
```

### Case-sensitive search

```bash
java Search Pikachu demo.txt
```

### Case-insensitive search

Use the -i option to ignore uppercase and lowercase differences.

```bash
java Search -i Pikachu demo.txt
```

### Search for multiple words

Use quotation marks when searching for a phrase.

```bash
java Search "Team Rocket" demo.txt
```

### Search with no matching results

```bash
java Search Squirtle demo.txt
```

### Search in a non-existing file

```bash
java Search Pikachu missing.txt
```

### Invalid number of arguments

```bash
java Search Pikachu
```

## 4. Using the search command

To use the command syntax specified in the assignment,
create a temporary terminal alias (macOS/Linux):

```bash
alias search='java -cp . Search'
```

The program can then be executed using:

```bash
search Pikachu demo.txt
search -i Pikachu demo.txt
search "Team Rocket" demo.txt
```

The alias must be recreated when opening a new terminal session.

## 5. Current functionality

- Case-sensitive substring matching
- Case-insensitive matching (-i)
- Searching for multiple words
- File-reading error handling
- Command argument validation

## 6. Project structure

- Search.java – Main program
- demo.txt – Pokémon-themed test data
- README.md – Compilation and usage instructions