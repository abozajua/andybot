package andybot;

import cs15.prj.andyBotSupport.CS15MazeSolverSupport;
import cs15.prj.andyBotSupport.CS15Robot;

public class MazeSolver extends CS15MazeSolverSupport {

    /**
     * This is the constructor of the MazeSolver class.
     */
    public MazeSolver(CS15Robot andyBot) {
        // **Please do not alter this part of the code**
        super();
        this.solve(andyBot);
    }

    /**
     * The method can manipulate an andybot instance to solve the maze.
     */
    public void solve(CS15Robot andyBot) {
        /**
         * These are the steps the robot has to take.
         */
        andyBot.moveUp(1);
        andyBot.shuffleLeft(2);
        andyBot.moveUp(2);
        andyBot.shuffleLeft(1);
        andyBot.moveUp(1);
        andyBot.shuffleLeft(1);
        andyBot.moveUp(2);
        andyBot.shuffleRight(3);
        andyBot.moveUp(2);
        andyBot.shuffleRight(2);

        /**
         * This method returns a different number to solve the road block each time.
         */
        this.solveRoadBlock(this.getHint());

        /**
         * Andybot passed the road block and complete the maze here.
         */
        andyBot.moveUp(2);

    }

    /**
     * Solves a roadblock using the passed in integer.
     */
    public void solveRoadBlock(int x) {
        this.enterPassword(x * 4 - 6);
    }

}