# Assignment 1: Object-Oriented Student Management System

A small Java console program that manages students and courses. It is built around two
classes, `Student` and `Course`, and a driver program `Main` that shows how they work
together and processes an array of students.

**Version:** v1.0 &nbsp;|&nbsp; **Language:** Java (JDK 23) &nbsp;|&nbsp; **IDE:** IntelliJ IDEA 2026.3.1

---

## Table of Contents

- [A. Project Overview](#a-project-overview)
- [B. Class Descriptions](#b-class-descriptions)
- [C. Instructions to Compile and Run](#c-instructions-to-compile-and-run)
- [D. Screenshots](#d-screenshots)
- [E. Reflection](#e-reflection)
- [Repository Structure](#repository-structure)
- [Git Workflow](#git-workflow)

---

## A. Project Overview

### Purpose

The program models a simple university setting:

- a **student** has a name, ID, major, GPA and earned credits;
- a **course** has a name, an instructor and a fixed number of seats filled with students.

The driver program creates five students, changes their GPAs and credits, enrolls them in a
course, and prints statistics: the course average GPA, the student with the most credits,
the student with the highest GPA, the number of honors students and the total credits.
It also tries several invalid operations to show that the classes reject bad data.

### Classes at a glance

| Class | Role |
|-------|------|
| `Student` | Stores one student's data. All fields are private; access goes through validated getters and setters. |
| `Course` | Stores course info and an array of `Student` objects (composition). Calculates the average GPA and finds the highest-credit student. |
| `Main` | Driver program. Runs the demo and contains the static array methods `getTopStudent`, `countHonors`, `totalCredits`. |

### How the project uses the topics from class

| Topic | Where it is used |
|-------|------------------|
| Data types and variables | `String` for text, `double` for GPA, `int` for credits, `boolean` for `isHonors()` |
| Conditions | Validation in setters, honors check, null checks, finding a maximum |
| Loops | `for` / for-each loops over student arrays in `Course` and `Main` |
| Arrays of objects | `Student[] students` inside `Course`; `Student[]` of five students in `Main` |
| Classes, objects, constructors | `Student(name, id, major)`, `Course(courseName, instructor, size)` |
| Encapsulation and data hiding | Every field is `private`; other classes use only public methods |
| Getters and setters | Setters validate input (GPA between 0.0 and 4.0, non-negative credits, non-empty names) |
| Abstraction | `Main` calls `courseAverageGPA()` without knowing how the array is stored or walked |
| Composition | `Course` *has* an array of `Student` objects |
| Error handling | `IllegalArgumentException`, `IndexOutOfBoundsException`, `IllegalStateException` for bad input |

---

## B. Class Descriptions

A full UML class diagram is in [`docs/uml-diagram.md`](docs/uml-diagram.md). Short version:

```mermaid
classDiagram
    direction LR
    class Student {
        -String name
        -String id
        -String major
        -double gpa
        -int credits
        +addCredits(int c)
        +updateGPA(double newGPA)
        +isHonors() boolean
        +toString() String
    }
    class Course {
        -String courseName
        -String instructor
        -Student[] students
        +addStudent(Student s, int index)
        +courseAverageGPA() double
        +highestCreditStudent() Student
        +toString() String
    }
    Course "1" *-- "0..*" Student : students[]
```

### `Student` ([src/Student.java](src/Student.java))

**Private fields**

| Field | Type | Meaning |
|-------|------|---------|
| `name` | `String` | Full name |
| `id` | `String` | Student ID |
| `major` | `String` | Academic program |
| `gpa` | `double` | Current GPA, 0.0 to 4.0 |
| `credits` | `int` | Total earned credits, never negative |

**Constructor**

```java
public Student(String name, String id, String major)
```

Takes the name, ID and major, checks that none of them is empty, and sets `gpa = 0.0` and
`credits = 0`.

**Methods**

| Method | What it does |
|--------|--------------|
| `getName()`, `getId()`, `getMajor()`, `getGpa()`, `getCredits()` | Return the field values |
| `setName()`, `setId()`, `setMajor()` | Change text fields; reject `null` or blank strings |
| `setGpa(double)` | Sets the GPA; rejects values outside 0.0 to 4.0 |
| `setCredits(int)` | Sets credits; rejects negative values |
| `addCredits(int c)` | Adds `c` credits; `c` must be positive |
| `updateGPA(double newGPA)` | Sets a new GPA using the same check as `setGpa` |
| `isHonors()` | Returns `true` if GPA is 3.5 or higher |
| `toString()` | Returns e.g. `Student[id=S001, name=Alice Johnson, major=Computer Science, gpa=3.80, credits=60, HONORS]` |

The limits (`MIN_GPA`, `MAX_GPA`, `HONORS_THRESHOLD`) are named constants rather than numbers
scattered across the code.

### `Course` ([src/Course.java](src/Course.java))

**Private fields**

| Field | Type | Meaning |
|-------|------|---------|
| `courseName` | `String` | Name of the course |
| `instructor` | `String` | Instructor's name |
| `students` | `Student[]` | Fixed-size array of enrolled students; empty seats are `null` |

**Constructor**

```java
public Course(String courseName, String instructor, int size)
```

Creates the course and an empty `Student[size]` array. The size must be positive.

**Methods**

| Method | What it does |
|--------|--------------|
| `addStudent(Student s, int index)` | Puts a student into seat `index`. Throws an exception if `s` is `null`, the index is out of range, or the seat is taken. |
| `courseAverageGPA()` | Average GPA of enrolled students, skipping empty seats. Returns 0.0 for an empty course. |
| `highestCreditStudent()` | Student with the most credits, or `null` if nobody is enrolled. |
| `toString()` | Course summary: name, instructor, seats filled, average GPA, and one line per seat. |
| `getCapacity()`, `getEnrolledCount()`, `getStudent(int)` | Read-only helpers. The array itself is never returned, so outside code cannot change it. |

**Composition relationship**

`Course` *has-a* collection of `Student` objects. The array is created inside the `Course`
constructor and is `private final`. Students can only get into it through `addStudent`,
which checks every input. `Course` reads student data only through public getters
(`s.getGpa()`, `s.getCredits()`), so it never touches `Student`'s private fields either.

### `Main` ([src/Main.java](src/Main.java))

The driver runs in three parts:

1. **Course interaction:** creates 5 students, changes their GPAs and credits, prints them with
   `toString()`, adds them to a 6-seat course, and prints the highest-credit student and the
   average GPA.
2. **Array processing:** three static methods work on a `Student[]` of five students:
   - `Student getTopStudent(Student[] arr)` returns the student with the highest GPA
   - `int countHonors(Student[] arr)` returns how many students have GPA of 3.5 or more
   - `int totalCredits(Student[] arr)` returns the sum of all credits

   All three skip `null` entries and handle a `null` array safely.
3. **Error handling:** tries invalid operations (bad index, taken seat, null student,
   GPA 4.7, negative credits, empty name, course of size 0). Each one is caught and printed,
   and the program shows that the objects were not changed.

---

## C. Instructions to Compile and Run

Requirements: JDK 8 or newer. Developed and tested with JDK 23 in IntelliJ IDEA 2026.3.1.

```bash
cd src
javac *.java
java Main
```

To keep `.class` files out of the source folder:

```bash
javac -d out src/*.java
java -cp out Main
```

In IntelliJ IDEA: open the project folder, mark `src` as *Sources Root*, then run `Main`.

---

## D. Screenshots

### 1. Compiling, creating students and the course

Five students are created with GPA 0.0 and 0 credits, then updated. Honors students
(GPA of 3.5 or more) are marked. The course has 6 seats with 5 filled; seat 5 is empty.
The highest-credit student (Dan Brown, 75) and the average GPA (3.43) are printed.

![Compile and Part 1 output](docs/screenshots/01-compile-and-part1.png)

### 2. Student array processing

Results of the three static methods on the array of five students.

![Part 2 array processing](docs/screenshots/02-array-processing.png)

Checking the numbers by hand:

| Student | GPA | Credits | Honors |
|---------|-----|---------|--------|
| Alice Johnson | 3.80 | 60 | yes |
| Bob Smith | 3.20 | 45 | no |
| Carol White | **3.95** | 42 | yes |
| Dan Brown | 2.70 | **75** | no |
| Eva Green | 3.50 | 50 | yes (exactly 3.5) |
| **Result** | avg = 17.15 / 5 = **3.43** | total = **272** | **3** |

### 3. Error handling

Every invalid operation is rejected with a clear message, and the student data stays the same.

![Part 3 error handling](docs/screenshots/03-error-handling.png)

---

## E. Reflection

This assignment showed me how much of a class's design is about what it *refuses* to do. 
Java is new language for me but remind me c++.Writing getters and setters looks like 
boilerplate at first, but once the setters started checking input (GPA between 0.0 and 4.0,
credits never negative, names never blank), a `Student` object could no longer end up in an
impossible state. The same idea applied to `Course`: keeping the `Student[]` array private
and only exposing `addStudent` and thecalculation methods means nobody can overwrite a seat
by accident or put `null` where a student should be. I also practised composition,
where `Course` is built *from* `Student` objects and works with them only through
their public methods, and I wrote static helper methods that loop over an array of objects
to find a maximum, count matches and sum values.

The main challenges were the edge cases. A fixed-size array has empty seats, so every loop
in `Course` and every static method in `Main` has to skip `null` entries. Otherwise the
average GPA would be wrong or the program would crash with a `NullPointerException`. I had
to decide what an empty course should return (0.0 average, `null` top student) and which
exception fits each kind of mistake (`IndexOutOfBoundsException` for a bad seat number,
`IllegalStateException` for a taken seat, `IllegalArgumentException` for invalid values).
A smaller surprise was that `String.format` on my Windows machine printed `3,80` instead of
`3.80` because of the system locale, so I fixed the locale to `Locale.US`. Overall,
encapsulation made the code easier to trust and to change: the validation rules live in one
place, the rest of the program depends only on public methods, and the internal storage of
`Course` could be swapped for an `ArrayList` later without touching `Main`.

---

## Repository Structure

```
assignment1-student-management/
├── src/
│   ├── Student.java
│   ├── Course.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   │   ├── 01-compile-and-part1.png
│   │   ├── 02-array-processing.png
│   │   └── 03-error-handling.png
│   └── uml-diagram.md
├── README.md
└── .gitignore
```

## Git Workflow

Each part of the work was done on its own feature branch and merged into `main`
(`git merge --no-ff`, so every branch stays visible in the history). Commit messages follow
the Conventional Commits style:

| Branch | Commit |
|--------|--------|
| `main` | `init: project structure and base files` |
| `feature/student` | `feat(student): implemented Student class` |
| `feature/course` | `feat(course): added Course class with composition` |
| `feature/driver` | `feat(driver): created Main program and array processing` |
| `docs/readme` | `docs(readme): added project overview and instructions` |
| `docs/readme` | `docs(screenshots): added program output screenshots and UML diagram` |
| `chore/cleanup` | `perf(cleanup): code formatting and minor fixes` |
| `main` | `release: v1.0` (tagged `v1.0`) |

View the history with:

```bash
git log --oneline --graph --all
```
