package com.ncr.test.pyramid.solver.impl;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.solver.PyramidSolver;
import java.util.Arrays;


/**
 * TASK 3: Efficient implementation using Dynamic Programming
 *
 * Approach:
 * - Bottom-up dynamic programming using a rolling 1D array.
 * - Starts at the single bottom element and moves upward.
 * - Each row computes maximum sums reachable from the row below.
 * - Works for large pyramids due to low time and space complexity.
 *
 *  Assumptions:
 * - Pyramid is inverted (bottom row has 1 element, top row has N elements).
 * - Each step can move to one of the two adjacent positions in the row above.
 *
 * - Time Complexity: O(n^2)
 * - Space Complexity: O(n)
 */
public class YourSolver implements PyramidSolver {


    @Override
    public long pyramidMaximumTotal(Pyramid pyramid) {
        validateInput(pyramid);

        int rows = pyramid.getRows();
        if (rows == 0) return 0;
        if (rows == 1) return pyramid.get(0, 0);

        long[] prev = new long[]{pyramid.get(rows - 1, 0)};

        for (int row = rows - 2; row >= 0; row--) {
            long[] current = computeCurrentRow(pyramid, row, prev);
            prev = current;
        }

        return findMax(prev);
    }

    /** Validate input pyramid */
    private void validateInput(Pyramid pyramid) {
        if (pyramid == null) {
            throw new IllegalArgumentException("Pyramid cannot be null");
        }
    }

    /** Compute maximum sums for current row based on previous row */
    private long[] computeCurrentRow(Pyramid pyramid, int row, long[] prev) {
        int currentRowSize = pyramid.getRows()  - row;
        long[] current = new long[currentRowSize];
        Arrays.fill(current, Long.MIN_VALUE);

        for (int col = 0; col < currentRowSize; col++) {
            long cellValue = pyramid.get(row, col);
            current[col] = computeMaxForCell(cellValue, col, prev);
        }

        return current;
    }

    /** Compute maximum sum for a single cell in current row */
    private long computeMaxForCell(long cellValue, int col, long[] prev) {
        long max = Long.MIN_VALUE;

        // From left-adjacent below
        if (col > 0 && prev[col - 1] != Long.MIN_VALUE) {
            max = cellValue + prev[col - 1];
        }

        // From directly below
        if (col < prev.length && prev[col] != Long.MIN_VALUE) {
            max = Math.max(max, cellValue + prev[col]);
        }

        return max;
    }


    /** Find maximum sum in the top row */
    private long findMax(long[] rowValues) {
        long max = Long.MIN_VALUE;
        for (long val : rowValues) {
            max = Math.max(max, val);
        }
        if (max == Long.MIN_VALUE) {
            throw new IllegalStateException("No valid path found in pyramid");
        }
        return max;
    }
}
