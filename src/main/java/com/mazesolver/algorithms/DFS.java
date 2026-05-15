package com.mazesolver.algorithms;

import com.mazesolver.datastructures.Stack;
import com.mazesolver.model.Maze;
import com.mazesolver.model.SolverResult;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DFS {

    public static SolverResult solve(Maze maze) {
        int[] start = maze.getStart();
        int[] end = maze.getEnd();
        int rows = maze.getRows(), cols = maze.getCols();

        Stack<int[]> stack = new Stack<>(rows * cols);
        boolean[][] visited = new boolean[rows][cols];
        Map<String, int[]> parent = new HashMap<>();
        List<int[]> visitedOrder = new ArrayList<>();

        stack.push(start);
        visited[start[0]][start[1]] = true;

        while (!stack.isEmpty()) {
            int[] curr = stack.pop();
            visitedOrder.add(curr);

            if (curr[0] == end[0] && curr[1] == end[1]) {
                return new SolverResult(visitedOrder, buildPath(parent, start, end));
            }

            for (int[] nb : maze.getGraph().getNeighbors(curr[0], curr[1])) {
                if (!visited[nb[0]][nb[1]]) {
                    visited[nb[0]][nb[1]] = true;
                    parent.put(key(nb), curr);
                    stack.push(nb);
                }
            }
        }
        return null;
    }

    private static List<int[]> buildPath(Map<String, int[]> parent, int[] start, int[] end) {
        List<int[]> path = new ArrayList<>();
        int[] cur = end;
        while (!(cur[0] == start[0] && cur[1] == start[1])) {
            path.add(0, cur);
            cur = parent.get(key(cur));
        }
        path.add(0, start);
        return path;
    }

    private static String key(int[] cell) {
        return cell[0] + "," + cell[1];
    }
}
