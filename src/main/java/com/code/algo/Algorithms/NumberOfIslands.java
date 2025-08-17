package com.code.algo.Algorithms;

import java.util.LinkedList;
import java.util.Queue;

// Graph Traversal (BFS/DFS)
// (LeetCode #200) https://leetcode.com/problems/number-of-islands/description/
public class NumberOfIslands {

    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int numIslands = 0;
        int rows = grid.length;
        int cols = grid[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1') {
                    numIslands++;
                    bfs(grid, i, j);
                }
            }
        }

        return numIslands;
    }

//    Tempo	O(m×n)
//    Espaço (pior caso)	O(m×n)
    private static void dfs (char[][] grid, int row, int col) {
        int rows = grid.length;
        int cols = grid[0].length;

        if (row < 0 || col < 0 || row >= rows || col >= cols || grid[row][col] == '0') {
            return;
        }

        // Marcar a célula atual como visitada (transformar em '0')
        grid[row][col] = '0';

        // Visitar todas as células adjacentes (cima, baixo, esquerda, direita)
        dfs(grid, row - 1, col); // cima
        dfs(grid, row + 1, col); // baixo
        dfs(grid, row, col - 1); // esquerda
        dfs(grid, row, col + 1); // direita
    }

//    Tempo	O(m×n)	O(m×n)
//    Espaço (pior caso)	O(min(m,n))
    private static void bfs(char[][] grid, int row, int col) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{row, col});
        grid[row][col] = '0'; // Mark as visited

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}}; // 4 directions

        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            for (int[] dir : directions) {
                int newRow = current[0] + dir[0];
                int newCol = current[1] + dir[1];

                if (newRow >= 0 && newCol >= 0 && newRow < rows && newCol < cols
                        && grid[newRow][newCol] == '1') {
                    grid[newRow][newCol] = '0'; // Mark as visited
                    queue.add(new int[]{newRow, newCol});
                }
            }
        }
    }

    public static void main(String[] args) {
        // Test case 1
        char[][] grid1 = {
                {'1','1','1','1','0'},
                {'1','1','0','1','0'},
                {'1','1','0','0','0'},
                {'0','0','0','0','0'}
        };
        System.out.println("Number of islands (test case 1): " + numIslands(grid1)); // 1

        // Test case 2
        char[][] grid2 = {
                {'1','1','0','0','0'},
                {'1','1','0','0','0'},
                {'0','0','1','0','0'},
                {'0','0','0','1','1'}
        };
        System.out.println("Number of islands (test case 2): " + numIslands(grid2)); // 3

        // Edge case: empty grid
        char[][] grid3 = {};
        System.out.println("Number of islands (empty grid): " + numIslands(grid3)); // 0

        // Edge case: all water
        char[][] grid4 = {
                {'0','0','0'},
                {'0','0','0'},
                {'0','0','0'}
        };
        System.out.println("Number of islands (all water): " + numIslands(grid4)); // 0

        // Edge case: single cell land
        char[][] grid5 = {{'1'}};
        System.out.println("Number of islands (single cell): " + numIslands(grid5)); // 1
    }

}
