package com.mazesolver.model;

import com.mazesolver.datastructures.Graph;
import java.util.Arrays;
import java.util.Random;

public class Maze {
    public static final int WALL = 0;
    public static final int PATH = 1;

    private final int rows;
    private final int cols;
    private final int[][] grid;
    private final int[] start;
    private final int[] end;
    private Graph graph;

    public Maze(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new int[rows][cols];
        this.start = new int[]{1, 1};
        this.end = new int[]{rows - 2, cols - 2};
        generate();
    }

    private void generate() {
        for (int[] row : grid) Arrays.fill(row, WALL);
        generateDFS(1, 1, new Random());
        buildGraph();
    }

    private void generateDFS(int row, int col, Random rand) {
        grid[row][col] = PATH;
        int[][] dirs = {{0, 2}, {0, -2}, {2, 0}, {-2, 0}};
        shuffle(dirs, rand);
        for (int[] dir : dirs) {
            int nr = row + dir[0];
            int nc = col + dir[1];
            if (nr > 0 && nr < rows - 1 && nc > 0 && nc < cols - 1 && grid[nr][nc] == WALL) {
                grid[row + dir[0] / 2][col + dir[1] / 2] = PATH;
                generateDFS(nr, nc, rand);
            }
        }
    }

    private void shuffle(int[][] arr, Random rand) {
        for (int i = arr.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int[] tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
    }

    private void buildGraph() {
        graph = new Graph(rows, cols);
        int[][] dirs = {{0, 1}, {1, 0}};
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == PATH) {
                    for (int[] dir : dirs) {
                        int nr = r + dir[0], nc = c + dir[1];
                        if (nr < rows && nc < cols && grid[nr][nc] == PATH) {
                            graph.addEdge(r, c, nr, nc);
                        }
                    }
                }
            }
        }
    }

    public int[][] getGrid() { return grid; }
    public int[] getStart() { return start; }
    public int[] getEnd() { return end; }
    public Graph getGraph() { return graph; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
}
