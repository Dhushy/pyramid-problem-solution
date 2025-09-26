package com.ncr.test.pyramid.solver;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.data.PyramidGenerator;
import com.ncr.test.pyramid.data.impl.RandomPyramidGenerator;
import com.ncr.test.pyramid.solver.impl.YourSolver;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class YourSolverTest {
    private static final int MAX_DEPTH = 100;

    private static final int[][] SAMPLE_DATA = {
            { 5, 9, 8, 4 },
            { 6, 4, 5, 0 },
            { 6, 7, 0, 0 },
            { 3, 0, 0, 0 }
    };
    private static final int[][] DEMO_DATA = {
            { 59, 207, 98, 95 },
            { 87,   1, 70,  0 },
            { 36,  41,  0,  0 },
            { 23,   0,  0,  0 }
    };

    private static final int[][] SINGLE_ELEMENT = {
            { 42 }
    };

    private static final int[][] TWO_ROWS = {
            { 3, 5 },
            { 7, 0 }
    };

    private static final int[][] ALL_ZEROS = {
            {0, 0, 0},
            {0, 0},
            {0}
    };

    private static final int[][] NEGATIVES = {
            {-1, -2, -3},
            {-4, -5},
            {-6}
    };

    private static final int[][] data = {
            { 1, 2, 3, 4 },
            { 4, 3, 2, 0 },
            { 1, 2, 0, 0 },
            { 5, 0, 0, 0 }
    };

    protected PyramidSolver solver;

    @Before
    public void setUp() {
        solver = new YourSolver();
    }

    @Test
    public void solverHandlesSampleData() {
        Pyramid pyramid = new Pyramid(SAMPLE_DATA);
        assertEquals("Max path in Sample pyramid", 24, solver.pyramidMaximumTotal(pyramid));
    }

    @Test
    public void solverHandlesDemoData() {
        Pyramid pyramid = new Pyramid(DEMO_DATA);
        assertEquals("Max path in Demo pyramid", 353, solver.pyramidMaximumTotal(pyramid));
    }

    @Test
    public void solverSurvivesLargeData() {
        PyramidGenerator generator = new RandomPyramidGenerator(MAX_DEPTH, 1000);
        Pyramid pyramid = generator.generatePyramid();
        assertTrue("Max path in a large pyramid not positive", solver.pyramidMaximumTotal(pyramid) > 0L);
    }

    @Test
    public void solverHandlesRandomData() {
        RandomPyramidGenerator.setRandSeed(25321L);  // ensure pyramid contents
        final PyramidGenerator generator = new RandomPyramidGenerator(5, 99);
        final Pyramid pyramid = generator.generatePyramid();

        assertEquals("Max path in 'random' pyramid", 398, this.solver.pyramidMaximumTotal(pyramid));
    }

    // ---------- Additional Tests ----------
   @Test
    public void solverHandlesSingleElement() {
        Pyramid pyramid = new Pyramid(SINGLE_ELEMENT);
        assertEquals("Single element pyramid", 42, solver.pyramidMaximumTotal(pyramid));
    }

    @Test
    public void solverHandlesTwoRows() {
        Pyramid pyramid = new Pyramid(TWO_ROWS);
        assertEquals("Two-row pyramid", 12, solver.pyramidMaximumTotal(pyramid));
    }

    @Test
    public void solverHandlesAllZeros() {
        Pyramid pyramid = new Pyramid(ALL_ZEROS);
        assertEquals("All zeros pyramid", 0, solver.pyramidMaximumTotal(pyramid));
    }

    @Test
    public void solverHandlesNegativeNumbers() {
        Pyramid pyramid = new Pyramid(NEGATIVES);
        assertEquals("Negative numbers pyramid", -11, solver.pyramidMaximumTotal(pyramid));
    }

    @Test
    public void solverHandlesMaxSize() {
        final int MAX = 500; // Adjust based on memory if needed
        PyramidGenerator generator = new RandomPyramidGenerator(MAX, 1000);
        Pyramid pyramid = generator.generatePyramid();
        long result = solver.pyramidMaximumTotal(pyramid);
        assertTrue("Max path sum should be positive", result > 0);
    }

    @Test
    public void solverHandlesZigZagPath() {
        Pyramid pyramid = new Pyramid(data);
        assertEquals(13, solver.pyramidMaximumTotal(pyramid));
    }

    @Test(expected = IllegalArgumentException.class)
    public void pyramidMaximumTotalThrowsForNull() {
        solver.pyramidMaximumTotal(null);
    }

}
