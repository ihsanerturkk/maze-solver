package com.mazesolver.ui;

import com.mazesolver.algorithms.BFS;
import com.mazesolver.algorithms.DFS;
import com.mazesolver.model.Maze;
import com.mazesolver.model.SolverResult;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.List;

public class MazeApp extends Application {

    private static final int ROWS = 21;
    private static final int COLS = 21;
    private static final int CELL = 28;

    private static final Color C_WALL    = Color.rgb(28, 28, 36);
    private static final Color C_PATH    = Color.rgb(245, 245, 250);
    private static final Color C_START   = Color.rgb(46, 204, 113);
    private static final Color C_END     = Color.rgb(231, 76, 60);
    private static final Color C_VISITED = Color.rgb(100, 181, 246, 0.65);
    private static final Color C_SOL     = Color.rgb(255, 213, 0);

    private Maze maze;
    private Canvas canvas;
    private GraphicsContext gc;
    private Timeline timeline;
    private Label statusLabel;

    @Override
    public void start(Stage stage) {
        maze = new Maze(ROWS, COLS);

        canvas = new Canvas(COLS * CELL, ROWS * CELL);
        gc = canvas.getGraphicsContext2D();
        drawMaze(null, null);

        ComboBox<String> algoBox = new ComboBox<>();
        algoBox.getItems().addAll("BFS  (Shortest Path)", "DFS");
        algoBox.setValue("BFS  (Shortest Path)");
        algoBox.setStyle("-fx-font-size: 13px;");

        Button solveBtn = makeButton("Solve", "#2ecc71");
        Button newBtn   = makeButton("New Maze", "#3498db");
        Button resetBtn = makeButton("Reset", "#95a5a6");

        statusLabel = new Label("Select an algorithm and click Solve.");
        statusLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #555;");

        solveBtn.setOnAction(e -> {
            if (timeline != null) timeline.stop();
            drawMaze(null, null);
            SolverResult result = algoBox.getValue().startsWith("BFS")
                    ? BFS.solve(maze) : DFS.solve(maze);
            if (result != null) animate(result, algoBox.getValue().trim());
            else statusLabel.setText("No path found!");
        });

        newBtn.setOnAction(e -> {
            if (timeline != null) timeline.stop();
            maze = new Maze(ROWS, COLS);
            drawMaze(null, null);
            statusLabel.setText("New maze generated. Click Solve.");
        });

        resetBtn.setOnAction(e -> {
            if (timeline != null) timeline.stop();
            drawMaze(null, null);
            statusLabel.setText("Reset. Click Solve to run again.");
        });

        HBox controls = new HBox(10, algoBox, solveBtn, newBtn, resetBtn);
        controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(10, 10, 6, 10));

        HBox legend = new HBox(18,
                legendItem(C_START, "Start"),
                legendItem(C_END, "End"),
                legendItem(C_VISITED, "Explored"),
                legendItem(C_SOL, "Path"));
        legend.setAlignment(Pos.CENTER);
        legend.setPadding(new Insets(0, 0, 6, 0));

        VBox bottom = new VBox(4, controls, legend, statusLabel);
        bottom.setAlignment(Pos.CENTER);
        bottom.setStyle("-fx-background-color: #f0f0f0;");
        bottom.setPadding(new Insets(0, 0, 10, 0));

        Label title = new Label("Maze Solver — DFS & BFS");
        title.setFont(Font.font("System", FontWeight.BOLD, 20));
        title.setPadding(new Insets(12, 0, 8, 0));

        BorderPane root = new BorderPane(canvas);
        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);
        root.setBottom(bottom);
        root.setStyle("-fx-background-color: #f0f0f0;");

        stage.setTitle("Maze Solver");
        stage.setScene(new Scene(root));
        stage.setResizable(false);
        stage.show();
    }

    private void drawMaze(List<int[]> visited, List<int[]> path) {
        int[][] grid = maze.getGrid();
        int[] s = maze.getStart(), e = maze.getEnd();

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                gc.setFill(grid[r][c] == Maze.WALL ? C_WALL : C_PATH);
                gc.fillRect(c * CELL, r * CELL, CELL, CELL);
            }
        }

        if (visited != null) {
            gc.setFill(C_VISITED);
            for (int[] cell : visited)
                gc.fillRect(cell[1] * CELL, cell[0] * CELL, CELL, CELL);
        }

        if (path != null) {
            gc.setFill(C_SOL);
            for (int[] cell : path)
                gc.fillRect(cell[1] * CELL, cell[0] * CELL, CELL, CELL);
        }

        drawSpecial(s[0], s[1], C_START, "S");
        drawSpecial(e[0], e[1], C_END, "E");
    }

    private void drawSpecial(int r, int c, Color color, String label) {
        gc.setFill(color);
        gc.fillRect(c * CELL, r * CELL, CELL, CELL);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("System", FontWeight.BOLD, 13));
        gc.fillText(label, c * CELL + 9, r * CELL + 18);
    }

    private void animate(SolverResult result, String algoName) {
        List<int[]> visited = result.visitedOrder();
        List<int[]> path = result.path();
        int[] s = maze.getStart(), e = maze.getEnd();
        final int[] idx = {0};

        timeline = new Timeline(new KeyFrame(Duration.millis(25), ev -> {
            if (idx[0] < visited.size()) {
                int[] cell = visited.get(idx[0]++);
                boolean special = (cell[0]==s[0]&&cell[1]==s[1]) || (cell[0]==e[0]&&cell[1]==e[1]);
                if (!special) {
                    gc.setFill(C_VISITED);
                    gc.fillRect(cell[1] * CELL, cell[0] * CELL, CELL, CELL);
                }
            } else {
                timeline.stop();
                drawMaze(visited, path);
                int steps = path != null ? path.size() - 1 : 0;
                statusLabel.setText(algoName + " done!  Path: " + steps
                        + " steps  |  Explored: " + visited.size() + " cells");
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        statusLabel.setText(algoName + " searching...");
    }

    private Button makeButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; "
                + "-fx-font-size: 13px; -fx-padding: 7 16; -fx-background-radius: 6; -fx-cursor: hand;");
        return btn;
    }

    private HBox legendItem(Color color, String label) {
        Rectangle rect = new Rectangle(14, 14);
        rect.setFill(color);
        rect.setArcWidth(3);
        rect.setArcHeight(3);
        Label lbl = new Label(label);
        lbl.setStyle("-fx-font-size: 11px; -fx-text-fill: #444;");
        HBox box = new HBox(5, rect, lbl);
        box.setAlignment(Pos.CENTER_LEFT);
        return box;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
