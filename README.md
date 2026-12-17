# Java Learnings and Code Practice

Hands-on Java exercises, organized by topic, as I learn the language and prepare for SDET roles. Each folder contains small, runnable programs that focus on one concept at a time.

## Topics Covered

| # | Topic | Folder | Status |
|---|-------|--------|--------|
| 01 | Variables and primitive types | [`src/variables`](src/variables) | Done |
| 02 | User input with `Scanner` | [`src/userInteractions`](src/userInteractions) | Done |
| 03 | Operators | — | Planned |
| 04 | Conditionals | — | Planned |
| 05 | Loops | — | Planned |
| 06 | Methods | — | Planned |
| 07 | Classes and OOP | — | Planned |

## Exercises

### 01 · Variables and primitive types

| File | What it practises |
|------|-------------------|
| [name_age_height.java](src/variables/name_age_height.java) | Declaring `byte`, `String`, `double` and `char` variables and printing them |
| [celsius_to_fahrenheit.java](src/variables/celsius_to_fahrenheit.java) | Arithmetic with `float` and `double` (°C → °F) |
| [convert_doube_to_int_and_back.java](src/variables/convert_doube_to_int_and_back.java) | Casting `double` → `int` → `double`, and `int` → `char` |

**Key takeaways**
- Casting a `double` to `int` truncates the decimal part (7.3 → 7); converting back does not restore it.
- A `char` is a numeric type underneath: `char c = 69;` holds `'E'`.

### 02 · User input with `Scanner`

| File | What it practises |
|------|-------------------|
| [UserInputMain.java](src/userInteractions/UserInputMain.java) | Reading a name and amounts; deposit and withdraw from a balance |
| [CoffeeOrder.java](src/userInteractions/CoffeeOrder.java) | Price × quantity, then adding a tip |
| [BillSplitter.java](src/userInteractions/BillSplitter.java) | Splitting a bill between people; remainder with `%` |
| [RestaurantBill.java](src/userInteractions/RestaurantBill.java) | GST and service charge as percentages; per-person share to two decimal places |
| [SwapTwoNumbers.java](src/userInteractions/SwapTwoNumbers.java) | Swapping two numbers using a temporary variable |

**Key takeaways**
- `Scanner` reads from `System.in`; use `nextInt()`, `nextDouble()` or `nextLine()` to match the input type.
- `nextInt()` and `nextDouble()` leave the newline behind, so a following `nextLine()` returns an empty string unless you consume it first.
- `%` gives the remainder of integer division.

## Folder Structure

```
src/
├── userInteractions/
│   ├── BillSplitter.java
│   ├── CoffeeOrder.java
│   ├── RestaurantBill.java
│   ├── SwapTwoNumbers.java
│   └── UserInputMain.java
└── variables/
    ├── celsius_to_fahrenheit.java
    ├── convert_doube_to_int_and_back.java
    └── name_age_height.java
```

## How to Run a File

Each exercise is a standalone Java file with a `main` method, declared in a package named after its folder. Compile and run from the `src` folder, using the package name:

```bash
cd src
javac variables/celsius_to_fahrenheit.java
java variables.celsius_to_fahrenheit
```

```bash
cd src
javac userInteractions/BillSplitter.java
java userInteractions.BillSplitter
```

In IntelliJ IDEA, open the project and click the green run arrow next to `main`.

## Requirements

- Java 17 or later (check with `java -version`)

## Next Steps

Finish the basic topics, then move on to methods, classes, and OOP. Later exercises will include JUnit tests.

## Author

Abhishek
