package com.mazesolver.datastructures;

import java.util.ArrayList;
import java.util.List;

public class Graph {
    private final int rows;
    private final int cols;
    private final List<List<int[]>> adjacencyList;

    public Graph(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.adjacencyList = new ArrayList<>(rows * cols);
        for (int i = 0; i < rows * cols; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    public void addEdge(int r1, int c1, int r2, int c2) {
        adjacencyList.get(r1 * cols + c1).add(new int[]{r2, c2});
        adjacencyList.get(r2 * cols + c2).add(new int[]{r1, c1});
    }

    public List<int[]> getNeighbors(int r, int c) {
        return adjacencyList.get(r * cols + c);
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
}
