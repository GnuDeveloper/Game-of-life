# Conway's Game of Life

Java implementation of Conway's Game of Life developed as a university project.

This project demonstrates the simulation of cellular automata using object-oriented programming principles in Java. The application models the classic Game of Life created by mathematician John Conway, where cell states evolve automatically based on predefined logical rules.

The goal of the project was to design a clean, maintainable Java application while applying core software engineering concepts such as class structure, state management, and algorithm implementation.

---

# Project Overview

Conway's Game of Life is a zero-player simulation where the evolution of the system depends entirely on its initial state.

The game takes place on a two-dimensional grid of cells.

Each cell can be in one of two states:

* Alive
* Dead

During each generation, the next state of every cell is calculated based on the number of living neighboring cells.

This creates complex and often unexpected patterns from very simple rules.

---

# Game Rules

For every generation:

1. Any live cell with fewer than two live neighbors dies (underpopulation)
2. Any live cell with two or three live neighbors survives
3. Any live cell with more than three live neighbors dies (overpopulation)
4. Any dead cell with exactly three live neighbors becomes alive (reproduction)

These simple rules generate dynamic and evolving structures across the grid.

---

# Main Features

## Grid-Based Simulation

* two-dimensional board representation
* automatic generation updates
* cell state tracking
* neighbor calculation logic

## Object-Oriented Design

* clean class structure
* separated game logic and state management

## University Project Scope

* algorithm implementation
* Java OOP practice
* simulation modeling
* problem-solving with structured logic

---

# Technology Stack

## Language

* Java

## Development Focus

* Object-Oriented Programming
* algorithm design
* state-based simulation
* clean code structure

## Tools

* IntelliJ IDEA / Eclipse
* Git
* GitHub

---

# Author

Developed as a university Java project with focus on software engineering fundamentals, algorithm implementation, and object-oriented system design.

---

# License

This repository is published for educational and portfolio purposes.

All rights reserved.
