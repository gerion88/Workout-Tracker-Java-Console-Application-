# Workout Tracker (Java Console Application)

A simple console-based Java application for tracking workout sessions.
The project demonstrates core Object-Oriented Programming principles,
state management, and clean separation of responsibilities.

---

## 🚀 Features

- Start a new workout session
- Add calories burned during the workout
- Set or increase workout duration
- Finish workout with confirmation if calories are zero
- View current workout details
- Store completed workouts in history
- Display workout history with summary information
- Input validation to prevent incorrect data
- Prevent changes after workout completion

---

## 🧠 Project Structure

- **WorkoutSession** — Model  
  Represents a single workout session and contains validation and state logic.

- **WorkoutService** — Service layer  
  Manages the current workout, handles business rules, and stores workout history.

- **Program** — Console UI  
  Handles user input, menu navigation, and output formatting.

- **FinishResult (enum)**  
  Represents possible results when attempting to finish a workout.

---

## 🛠 Technologies Used

- Java
- OOP principles:
  - Encapsulation
  - State management
  - Separation of concerns
- Collections (`List`, `ArrayList`)
- Console input/output (`Scanner`)

---

## ▶ How to Run

1. Open the project in IntelliJ IDEA (or any Java IDE)
2. Run the `Program` class
3. Follow the on-screen menu instructions

---

## 📋 Example Console Flow


1. Start new workout

2. Add calories

3. Set new duration

4. Add duration

5. Show current workout

6. Finish workout

7. Show workout history

8. Exit

Choose option: 1
Enter workout name: Chest
Enter duration (min): 40

Choose option: 2
Enter calories: 200

Choose option: 6
Workout finished!

Choose option: 7
--- HISTORY ---

1) Name: Chest | Duration: 40 | Calories: 200

---

## 🎯 What This Project Demonstrates

- Clean object-oriented design
- Proper use of getters/setters and validation
- Safe handling of user input
- Business logic separated from UI
- Managing object lifecycle and state
- Working with collections

---

## 📌 Notes

This project was created as a learning and portfolio project to practice Java fundamentals
and object-oriented design patterns. It can be extended with file persistence, statistics,
or a graphical interface.

---

## 📬 Author

Developed by **[Georgiy Ryazanov]**  
Java Developer (Junior)  