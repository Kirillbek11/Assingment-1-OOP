# Assingment-1-OOP
 OOP Assignment 1: Football Team

Variant 8: `FootballPlayer` (main entity) and `Team` (container).

The program creates football players and keeps them in a team. A team can add,
remove and find players, show who is available, find the top scorer and count
the average market value. Invalid values are rejected with `IllegalArgumentException`.

## Files

| File | Purpose |
|---|---|
| `src/FootballPlayer.java` | One player: data, validation, behaviour |
| `src/Team.java` | Stores players in an array |
| `src/Main.java` | Demonstrates every feature |
| `src/FootballPlayerTest.java` | 20 checks: normal, boundary, invalid |
| `uml.png` | UML class diagram |

## How to run

JDK 21 is used in the course.

```
javac -d out src/*.java
java -cp out Main
java -cp out FootballPlayerTest
```
For this assignment Claude was used for understanding the topic, and checking the code and making README file.
