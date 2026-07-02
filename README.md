# Hi sir!

# Laboratory Exercise 6: Calculator Refactoring (Jetpack Compose)

## Project Overview
This project contains the complete refactored implementation of the Android calculator application. Originally built using standard Android Views and XML files, the application has been completely migrated to a declarative UI paradigm using **Jetpack Compose** exclusively.

The refactored calculator handles basic arithmetic operations (Addition, Subtraction, Multiplication, and Division) but improves on standard layouts by introducing a rolling evaluation stack display. When a user inputs an expression like `3 + 3`, the screen dynamically retains and renders the entire mathematical stack string step-by-step instead of clearing the screen on an operator selection.

---

## Technical Specifications & Requirements Met
- **UI Framework:** Built 100% with Jetpack Compose components. No XML layout files or traditional views were utilized.
- **State Management:** Uses custom state management driven by `remember`.
- **Clean Code Architecture:** Clear separation of concerns. Arithmetic logic, token parsing, and formatting are separated from UI composables.
- **Responsive Grid:** Layout adapts across different screen sizes using weight and aspect ratio rules.

---

## Architectural Breakdown

### 1. State & Expression Parsing Logic
The calculator uses a sequential string-building approach. When an operator is selected, it prevents invalid consecutive operators. When evaluation is triggered (`=`), the expression is tokenized and evaluated from left to right, handling edge cases such as invalid input and division by zero.

### 2. UI Layout Architecture
The UI uses a dark-themed layout built with a `Column` container and `Arrangement.Bottom` alignment. This ensures the calculator keypad stays positioned at the bottom of the screen for ergonomic use. Button sizing is managed through weight distribution, with the `0` button spanning extra width.

---

## Core Module Overview

### Calculator State (CalculatorState.kt)

Path:
`app/src/main/java/com/example/composable_calculator/CalculatorState.kt`

This module handles the core logic of the calculator, including:

- Display state management
- Digit input handling
- Operator input validation
- Expression parsing into tokens
- Sequential evaluation of expressions
- Reset and clear functionality
- Error handling for invalid operations

The state logic ensures that user input flows correctly and that results are properly computed and displayed without breaking the UI state flow.
