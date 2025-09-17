package com.RecurrssionConcepts;

import java.util.ArrayList;
import java.util.Arrays;

public class MazeWithAllDirection {
    public static void main(String[] args) {
        boolean[][] board={
                {true,true,true},
                {true,true,true},
                {true,true,true},
        };
        int[][] path=new int[board.length][board[0].length];
        PathMatrix("",board,1,2,path,1);
    }

  static void  PathMatrix(String p, boolean[][] maze, int row, int col,int[][] path,int step) {
        if (row == maze.length - 1 && col == maze[0].length - 1) {
            path[row][col]=step;
            for(int[] arr:path){
                System.out.println(Arrays.toString(arr));
            }
           System.out.println(p);
            System.out.println();
            return;
        }

        path[row][col]=step;
        if (maze[row][col]) {
            maze[row][col]=false;
            if (row < maze.length - 1) {
                if (maze[row+1][col]) {
                    PathMatrix(p + "D", maze, row + 1, col, path, step+1);
                }
            }
            if (col < maze[0].length - 1) {
                if (maze[row][col+1]) {
                    PathMatrix(p + "R", maze, row, col + 1, path, step+1);
                }
            }
            if (row > 0) {
                if (maze[row-1][col]) {
                    PathMatrix(p + "U", maze, row - 1, col,path, step+1);
                }
            }
            if (col > 0) {
                if (maze[row][col-1]) {
                    PathMatrix(p + "L", maze, row, col - 1,path, step+1);
                }
            }
            maze[row][col]=true;
            path[row][col]=0;
        }
    }
  
}
