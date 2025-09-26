package com.ncr.test.pyramid.solver.impl;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.solver.PyramidSolver;

/**
 * TASK: 2
 *
 *  This is a straightforward recursive implementation to compute the maximum
 *  path sum in an inverted pyramid. The recursion starts at the single bottom element
 *  (assumed at column 0 of the last row) and moves upwards.
 *
 * Assumptions:
 *  - The pyramid is inverted (bottom has 1 element).
 *  - From any element, we can move to one of the two adjacent elements in the row above.
 *
 * Issues found and fixed:
 * 1. Base case was wrong - it returned 0 when reaching row 0, but should include the value at row 0
 * 2. Added bounds check for the right path to prevent IndexOutOfBoundsException.
 * 3. Uses Long.MIN_VALUE for invalid paths to ensure they are ignored in max calculation
 *
 * Note:
 *  * - This is not optimized for large pyramids (may cause stack overflow or redundant computations),
 *  *   but satisfies Task 2 requirements and passes unit tests.
 *
 *  Time Complexity: O(2^n) in worst case due to overlapping subproblems.
 *  Space Complexity: O(n) due to recursion stack.
 */
public class NaivePyramidSolver implements PyramidSolver {

    @Override
    public long pyramidMaximumTotal(Pyramid pyramid) {
        return getTotalAbove(pyramid.getRows() - 1, 0, pyramid);
    }

    /**
     * Recursively computes the maximum path sum from (row, col) to the top.
     */
    private long getTotalAbove(int row, int column, Pyramid pyramid) {
        // FIX 1: Base case should include the value at row 0, not return 0
        if (row == 0) {
            return pyramid.get(0, column);
        }

        int myValue = pyramid.get(row, column);

        // Recursive call to move directly upward (left path)
        long left = myValue + getTotalAbove(row - 1, column, pyramid);

        // Recursive call to move diagonally upward (right path)
        // Check bounds to avoid IndexOutOfBoundsException
        long right = (column + 1 < pyramid.getRows() - (row - 1))
                ? myValue + getTotalAbove(row - 1, column + 1, pyramid)
                : Long.MIN_VALUE;

        return Math.max(left, right);
    }


}