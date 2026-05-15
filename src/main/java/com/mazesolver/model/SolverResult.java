package com.mazesolver.model;

import java.util.List;

public record SolverResult(List<int[]> visitedOrder, List<int[]> path) {}
