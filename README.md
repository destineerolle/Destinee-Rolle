# Student Grade & GPA Tracker

## Description
A console-based Java application built for the Programming Principles I Honors Project. This program allows students to log their courses, credit hours, and numeric grades, automatically converts grades to letter and 4.0-scale values, calculates weighted cumulative GPA, and exports an official summary to a text file.

## How to Run the Program
1. Clone or download this repository to your local machine.
2. Open a terminal or IDE (such as VS Code, IntelliJ, or Eclipse) and navigate to the `src` folder.
3. Compile the Java files:
   ```bash
   javac Main.java Course.java Student.java
   ```
4. Run the program:
   ```bash
   java Main
   ```

## Features & Functionality
- **Course Management:** Add multiple courses with course codes, titles, credit hours, and numeric grades.
- **Automatic Grade Conversion:** Converts numeric scores (0–100) into standard letter grades (A–F) and 4.0 grade points.
- **Weighted GPA Calculation:** Computes cumulative GPA weighted by course credit hours.
- **Input Validation:** Prevents crashes from invalid user input using `try-catch` blocks.
- **File Export:** Saves a formatted transcript report to `transcript.txt`.

## Programming Principles I Concepts Used
- **Ch. 1–2 (Fundamentals):** Primitive data types (`int`, `double`, `char`, `boolean`), variables, and arithmetic expressions.
- **Ch. 3 (Selections):** `if-else` chains for letter grade ranges and `switch` statements for menu navigation and GPA points.
- **Ch. 4 (Strings & Math):** String formatting (`String.format`, `.toUpperCase()`, `.trim()`) and `Math.round()` for GPA precision.
- **Ch. 5 (Loops):** `while` loops for menu execution and input validation, plus enhanced `for` loops for iterating through courses.
- **Ch. 6 (Methods):** Modular helper methods with parameters and return values.
- **Ch. 7 (Data Organization):** `ArrayList<Course>` to dynamically store a student's schedule.
- **Ch. 9 (Objects & Classes):** Custom `Course` and `Student` classes utilizing `private` fields, constructors, getters, and setters.
- **Ch. 12 (Exception Handling & Text I/O):** `try-catch` handling for `InputMismatchException` and `IOException`, plus `PrintWriter` for text file output.

## Reflection
Working on this project strengthened my understanding of how multiple classes interact in an object-oriented program rather than putting all logic inside `main`. One of the biggest challenges was handling `Scanner` buffer issues when switching between numeric inputs (`nextInt`/`nextDouble`) and text inputs (`nextLine`), which I solved by creating dedicated validation methods that clear the scanner buffer safely.
