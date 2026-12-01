package gameLogic;

import static org.junit.Assert.assertEquals;


import org.junit.Test;


public class RenderDiffblueTest {
    /**
     * Test {@link Render#Render(Grid)}.
     *
     * <p>Method under test: {@link Render#Render(Grid)}
     */
    @Test

    public void testNewRender() {
        // Arrange, Act and Assert
        assertEquals(5, new Render(new Grid()).maxSpaces);
    }

    /**
     * Test {@link Render#printGrid()}.
     *
     * <p>Method under test: {@link Render#printGrid()}
     */
    @Test

    public void testPrintGrid() {
        // TODO: Diffblue Cover was only able to create a partial test for this method:
        //   Diffblue AI was unable to find a test

        // Arrange, Act and Assert
        new Render(new Grid()).printGrid();
    }
}
