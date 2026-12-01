package gameLogic;

import java.util.ArrayList;
import java.util.Arrays;

public class Move {

    private final Grid grid;
    private final NumberGeneration numGen;
    private int auxiliaryDimensionStart;
    private int auxiliaryDimensionEnd;
    private int auxiliaryDimensionIncrement;
    private int compareDimensionStart;
    private int compareDimensionEnd;
    private int compareDimensionIncrement;

    public Move(Grid grid, NumberGeneration numGen) {
        this.grid = grid;
        this.numGen = numGen;
    }

    private boolean is2048 = false;

    public boolean getIs2048() {
        return is2048;
    }

    //Check if there is any possible move
    public boolean moveCheck() {
        int compareDimensionCoordinate;
        //look for 0 values or the same values next to each other
        for (int i = 0; i < grid.getWidth(); i++) {
            compareDimensionCoordinate = 0;
            for (int j = 1; j < grid.getHeight(); j++) {
                if (grid.grid[i][j] == 0 || grid.grid[i][compareDimensionCoordinate] == 0 || grid.grid[j][i] == grid.grid[compareDimensionCoordinate][i] || grid.grid[i][j] == grid.grid[i][compareDimensionCoordinate])
                    return true;

                compareDimensionCoordinate++;
            }
        }

        return false;
    }

    private boolean setBasedOnDirrection(String moveDirection){
        switch (moveDirection) {
            case "up":                                          //moving all values from the top left most comparing row by row in the column and then iterating through columns with same compare process
                auxiliaryDimensionStart = 0;                    //start of columns
                auxiliaryDimensionEnd = grid.getWidth();        //value of end in columns
                auxiliaryDimensionIncrement = 1;                //column iterator
                compareDimensionStart = 0;                      //start position in row
                compareDimensionEnd = grid.getHeight();         //value of end of row
                compareDimensionIncrement = 1;                  //row iterator
                return true;
            case "down":                                        //moving all values from the bottom left most comparing row by row moving up in the column and then iterating through columns with same compare process
                auxiliaryDimensionStart = 0;                    //start of columns
                auxiliaryDimensionEnd = grid.getWidth();        //end of columns
                auxiliaryDimensionIncrement = 1;                //column iterator
                compareDimensionStart = grid.getHeight() - 1;   //start position in row
                compareDimensionEnd = -1;                       //value of end in row
                compareDimensionIncrement = -1;                 //row iterator
                return true;
            case "left":                                        //moving all values from the top left most comparing column by column and then iterating through rows with same compare process
                auxiliaryDimensionStart = 0;                    //start of rows
                auxiliaryDimensionEnd = grid.getHeight();       //end of rows
                auxiliaryDimensionIncrement = 1;                //row iterator
                compareDimensionStart = 0;                      //start of position in column
                compareDimensionEnd = grid.getWidth();          //value of end in columns
                compareDimensionIncrement = 1;                  //value of end in columns
                return true;
            case "right":                                       //moving all values from the top right most comparing column by column and then iterating through rows with same compare process
                auxiliaryDimensionStart = 0;                    //start of rows
                auxiliaryDimensionEnd = grid.getHeight();       //end of rows
                auxiliaryDimensionIncrement = 1;                //row iterator
                compareDimensionStart = grid.getWidth() - 1;    //start position in columns
                compareDimensionEnd = -1;                       //value of end in columns
                compareDimensionIncrement = -1;                 //column iterator
                return true;
            default:
                return false;
        }
    }

    public void move(String moveDirection) {
        boolean didMove = false;
        int compareColumnPosition;
        int compareRowPosition;
        int row;
        int column;


        if (!setBasedOnDirrection(moveDirection)){
            throw new IllegalArgumentException("Unknown move direction: " + moveDirection);
        }

        for (int i = auxiliaryDimensionStart; i != auxiliaryDimensionEnd; i += auxiliaryDimensionIncrement) {
            if (moveDirection.equals("up") || moveDirection.equals("down")) {
                compareRowPosition = compareDimensionStart;
                compareColumnPosition = i;
            } else {
                compareRowPosition = i;
                compareColumnPosition = compareDimensionStart;
            }

            for (int j = compareDimensionStart + compareDimensionIncrement; j != compareDimensionEnd; j += compareDimensionIncrement) {
                if (moveDirection.equals("up") || moveDirection.equals("down")) {
                    row = j;
                    column = i;
                } else {
                    column = j;
                    row = i;
                }

                didMove |= moveToEmpty(compareRowPosition,compareColumnPosition,row,column);

                ArrayList<Integer> compareVariables = new ArrayList<Integer>(
                        Arrays.asList(compareRowPosition, compareColumnPosition, j, 0)
                );

                //array output order: compareRowPosition,compareColumnPosition,j,didMove(bool in int form 0 - no, 1 -yes)
                combineIfEqual(compareRowPosition,compareColumnPosition,row,column,moveDirection,compareVariables);

                compareRowPosition = compareVariables.get(0);
                compareColumnPosition = compareVariables.get(1);
                j = compareVariables.get(2);
                if (compareVariables.get(3) == 1)
                    didMove = true;

            }
        }

        if (didMove) {
            numGen.newNum();
        }

    }

    private boolean moveToEmpty(int compareRowPosition, int compareColumnPosition, int row, int column) {
        if (grid.grid[compareRowPosition][compareColumnPosition] == 0) {
            if (grid.grid[row][column] != 0) {
                grid.grid[compareRowPosition][compareColumnPosition] = grid.grid[row][column];
                grid.grid[row][column] = 0;

                if (grid.grid[compareRowPosition][compareColumnPosition] == 2048)
                    is2048 = true;
                return true;
            }
        }
        return false;
    }

    //array output order: compareRowPosition,compareColumnPosition,j,didMove(bool in int form 0 - no, 1 -yes)
    private ArrayList<Integer> combineIfEqual(int compareRowPosition, int compareColumnPosition, int row, int column, String moveDirection, ArrayList<Integer> compareVariables) {
        //if the compare value is not 0 need to add is the following value is the same or move value it if it's different
        if (grid.grid[compareRowPosition][compareColumnPosition] != 0) {
            //if the values are the same and next to each other or only separated by 0 in the row/column they should be added up
            if (grid.grid[compareRowPosition][compareColumnPosition] == grid.grid[row][column]) {
                grid.grid[compareRowPosition][compareColumnPosition] += grid.grid[row][column];
                grid.grid[row][column] = 0;

                if (moveDirection.equals("up") || moveDirection.equals("down")){
                    compareRowPosition += compareDimensionIncrement;
                    compareVariables.set(0,compareRowPosition);
                }
                else {
                    compareColumnPosition += compareDimensionIncrement;
                    compareVariables.add(1,compareColumnPosition);
                }

                compareVariables.set(3, 1);
            }

            //if the values are next to each other or only separated by 0 in the row/column but are not the same - value needs to move next to non 0 value
            if (grid.grid[compareRowPosition][compareColumnPosition] != grid.grid[row][column] && grid.grid[row][column] != 0 && compareColumnPosition != (compareDimensionEnd + compareDimensionIncrement)) {
                if (moveDirection.equals("up") || moveDirection.equals("down")) {
                    compareRowPosition += compareDimensionIncrement;
                    compareVariables.set(0, compareRowPosition);
                    compareVariables.set(2, compareRowPosition);
                } else {
                    compareColumnPosition += compareDimensionIncrement;
                    compareVariables.set(1, compareColumnPosition);
                    compareVariables.set(2, compareColumnPosition);
                }
            }
        }
        //array output order: compareRowPosition,compareColumnPosition,j,didMove(bool in int form 0 - no, 1 -yes)
        return compareVariables;
    }
}

