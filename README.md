# java-oop-fundamentals

Console-based library management system built in Java applying core **Object-Oriented Programming (OOP)** principles: encapsulation, inheritance, modular class design, exception handling, and UML modeling.

## Features

* **Catalog Management:** View available books, add new titles (with auto-generated IDs), and remove books from the system.
* **User Registration & Tracking:** Register users with auto-generated IDs, search/delete users, and enforce a maximum limit of **2 borrowed books per user**.
* **Loan & Return Workflow:** Validates user existence, borrowing limits, and book stock before issuing a loan; automatically updates stock and user counts upon return.
* **Admin Authentication:** Password-protected admin menu (`Admin` inherits from `Usuario`) for managing books and users.
* **System Reporting:** Summary report displaying total registered users, books, and active loans.
* **Error Handling:** `try-catch` blocks handling `InputMismatchException` to prevent crashes on invalid console input.

## Class Diagram

![Class Diagram](./images/class-diagram.png)

## Project Structure

All classes live inside `library-management-system/ProyectoFinal`:

* `Libro.java` — Book model (`id`, `titulo`, `autor`, `fecha`, `stock`) with getters, setters, and stock control methods (`disminuirStock()`, `aumentarStock()`).
* `Usuario.java` — Base user model (`id`, `nombre`, `librosPrestados`) with loan eligibility checks (`puedePedir()`) and counter updates.
* `Admin.java` — Extends `Usuario` (`super(id, nombre)`) adding a `password` attribute and `login(String)` authentication.
* `Prestamo.java` — Loan record linking `idUsuario` and `idLibro`.
* `Biblioteca.java` — Core controller managing `usuarios`, `libros`, and `prestamos` via 2D arrays, handling CRUD operations, loans, returns, and reports.
* `Menu.java` — Main entry point (`main`) running the interactive console menus for both standard users and administrators.

## How to Run

1. Make sure you have **JDK** installed.
2. Clone the repository:
   ```bash
   git clone [https://github.com/damianwav/java-oop-fundamentals.git](https://github.com/damianwav/java-oop-fundamentals.git)
   ```
3. Navigate to the project folder, compile, and run:
   ```bash
   cd java-oop-fundamentals/library-management-system
   javac ProyectoFinal/*.java
   java ProyectoFinal.Menu
   ```

> **Default Admin Credentials (demo):** Password `1234`
