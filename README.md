# Maze Solver

A Java application that generates random mazes and solves them using **Depth-First Search (DFS)** and **Breadth-First Search (BFS)** algorithms, visualized with a JavaFX GUI.

## Features

- Random maze generation using recursive backtracking
- Animated pathfinding visualization
- Side-by-side comparison of DFS and BFS
- BFS always finds the shortest path

## Data Structures Used

| Structure | Used In | Purpose |
|-----------|---------|---------|
| `Stack<T>` | DFS algorithm | Tracks cells to explore (LIFO) |
| `Queue<T>` | BFS algorithm | Tracks cells to explore (FIFO) |
| `Graph` | Maze model | Adjacency list representation of maze connections |

> All data structures are implemented from scratch without using Java's built-in collections.

## Project Structure

```
src/main/java/com/mazesolver/
├── datastructures/
│   ├── Stack.java        # Array-based generic stack
│   ├── Queue.java        # Linked list-based generic queue
│   └── Graph.java        # Adjacency list graph
├── algorithms/
│   ├── DFS.java          # Depth-First Search using Stack
│   └── BFS.java          # Breadth-First Search using Queue
├── model/
│   ├── Maze.java         # Maze generation and graph building
│   └── SolverResult.java # Holds visited cells and final path
└── ui/
    └── MazeApp.java      # JavaFX application
```

## How to Run

**Requirements:** Java 17+, Maven

```bash
mvn javafx:run
```

## How It Works

1. A 21x21 maze is generated randomly using recursive backtracking (DFS)
2. The maze is represented as a `Graph` with adjacency lists
3. Select **BFS** or **DFS** and click **Solve**
4. Watch the algorithm explore the maze cell by cell
5. The final path is highlighted in yellow

## Color Legend

| Color | Meaning |
|-------|---------|
| Green | Start |
| Red | End |
| Light Blue | Explored cells |
| Yellow | Final path |
| Dark | Walls |
