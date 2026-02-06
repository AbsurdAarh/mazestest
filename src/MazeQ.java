//(c) A+ Computer Science
//www.apluscompsci.com
//Name - Aarsh Desai

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Arrays;
import static java.lang.System.*;

public class MazeQ
{
    private char[][] maze;
    private boolean exitFound;

    public MazeQ()
    {
        exitFound = false;
        maze = new char[0][0];
    }

    public MazeQ(char[][] m)
    {
        exitFound=false;
        maze = new char[m.length][m[0].length];
        for(int r= 0; r<maze.length; r++)
        {
            for(int c =0; c<maze[r].length; c++)
            {
                maze[r][c]=m[r][c];
            }
        }
    }

    public void checkForExitPath(int rr, int cc) {
        Queue<Integer> q = new LinkedList<Integer>();

        int[][] sh = new int[maze.length][maze[rr].length];

        for (int[] row : sh)
            Arrays.fill(row, Integer.MAX_VALUE);

        //your code goes here
        if (maze[rr][cc] == '#')
        {
            return;
        }

        q.add(rr);
        q.add(cc);
        sh[rr][cc] = 0;

        while(!q.isEmpty())
        {
            int r = q.remove();
            int c = q.remove();
            if(r == maze.length-1 && c == maze[0].length-1)
            {
                exitFound = true;
                return;
            }
            int distance = sh[r][c] + 1;

            if(r-1 >= 0 && maze[r-1][c] == '.' && sh[r-1][c] == Integer.MAX_VALUE)
            {
                sh[r-1][c] = distance;
                q.add(r-1);
                q.add(c);
            }

            if(r+1 < maze.length && maze[r+1][c] == '.' && sh[r+1][c] == Integer.MAX_VALUE)
            {
                sh[r+1][c] = distance;
                q.add(r+1);
                q.add(c);
            }

            if(c-1 >= 0 && maze[r][c-1] == '.' && sh[r][c-1] == Integer.MAX_VALUE)
            {
                sh[r][c-1] = distance;
                q.add(r);
                q.add(c-1);
            }

            if(c+1 < maze[0].length && maze[r][c+1] == '.' && sh[r][c+1] == Integer.MAX_VALUE)
            {
                sh[r][c+1] = distance;
                q.add(r);
                q.add(c+1);
            }
        }

        //use a Q to write a breadth first search
    }

    public boolean found()
    {
        return exitFound;
    }

    public String toString()
    {
        String output="";
        for(int r= 0; r<maze.length; r++)
        {
            for(int c =0; c<maze[r].length; c++)
            {
                output+=maze[r][c]+" ";
            }
            output+="\n";
        }
        return output;
    }
}