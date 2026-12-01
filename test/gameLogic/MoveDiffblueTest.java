package gameLogic;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;


import org.junit.Ignore;
import org.junit.Test;


public class MoveDiffblueTest {
    /**
     * Test getters and setters.
     *
     * <p>Methods under test:
     *
     * <ul>
     *   <li>{@link Move#Move(Grid, NumberGeneration)}
     *   <li>{@link Move#getIs2048()}
     * </ul>
     */
    @Test

    public void testGettersAndSetters() {
        // Arrange
        Grid grid = new Grid();

        // Act
        Move actualMove = new Move(grid, new NumberGeneration(new Grid()));

        // Assert
        assertFalse(actualMove.getIs2048());
    }

    /**
     * Test {@link Move#moveCheck()}.
     *
     * <p>Method under test: {@link Move#moveCheck()}
     */
    @Test

    public void testMoveCheck() {
        // Arrange
        Grid grid = new Grid();
        Move move = new Move(grid, new NumberGeneration(new Grid()));

        // Act and Assert
        assertTrue(move.moveCheck());
    }

    /**
     * Test {@link Move#move(String)}.
     *
     * <ul>
     *   <li>When {@code null}.
     * </ul>
     *
     * <p>Method under test: {@link Move#move(String)}
     */
    @Test
    @Ignore("TODO: Complete this test")

    public void testMove_whenNull() {
        // TODO: Diffblue Cover was only able to create a partial test for this method:
        //   Reason: No inputs found that don't throw a trivial exception.
        //   Diffblue Cover tried to run the arrange/act section, but the method under
        //   test threw
        //   java.lang.NullPointerException
        //       at gameLogic.Move.move(Move.java:57)
        //   See https://diff.blue/R013 to resolve this issue.

        // Arrange
        Grid grid = new Grid();
        Move move = new Move(grid, new NumberGeneration(new Grid()));

        // Act
        move.move(null);
    }

    /**
     * Test {@link Move#move(String)}.
     *
     * <ul>
     *   <li>When {@code right}.
     * </ul>
     *
     * <p>Method under test: {@link Move#move(String)}
     */
    @Test

    public void testMove_whenRight() {
        // TODO: Diffblue Cover was only able to create a partial test for this method:
        //   Diffblue AI was unable to find a test

        // Arrange
        Grid grid = new Grid();
        Move move = new Move(grid, new NumberGeneration(new Grid()));

        // Act
        move.move("right");
    }
}
