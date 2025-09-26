package com.ncr.test.pyramid;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.data.PyramidGenerator;
import com.ncr.test.pyramid.data.impl.RandomPyramidGenerator;
import com.ncr.test.pyramid.solver.PyramidSolver;
import com.ncr.test.pyramid.solver.impl.NaivePyramidSolver;

/**
 * TASK: This is your 1st task. 
 *
 * Notes / Comments:
 *
 * 1. NaivePyramidSolver has several issues:
 *    - Base case in recursion was incorrect (returned 0 instead of including the top element value).
 *    - Right-adjacent path could cause IndexOutOfBoundsException without proper bounds checking.
 *    - Uses plain recursion without memoization, which is very slow for larger pyramids.
 *
 * 2. Improvements / Fixes (as done in NaivePyramidSolver):
 *    - Fixed base case to include the value at row 0.
 *    - Added bounds check for the right path to prevent out-of-bounds access.
 *    - Returns Long.MIN_VALUE for invalid paths to ensure they are ignored in max calculation.
 *
 * 3. Testing / Validation:
 *    - Test pyramids of varying sizes (single element, two rows, sample and demo pyramids).
 *    - Edge cases: all zeros, negative numbers, left-heavy paths, and random pyramids.
 *    - Large pyramids: verify that recursion may fail due to stack overflow (hence NaivePyramidSolver is not suitable for large pyramids).
 *
 * 4. Known limitations:
 *    - NaivePyramidSolver is recursive without memoization.
 *    - Time complexity: O(2^n) in the worst case.
 *    - Space complexity: O(n) due to recursion stack.
 *
 * 5. Recommendation for production:
 *    - Use a Dynamic Programming solver (like YourSolver) for efficiency on large pyramids.
 */
public class OurProgram {

    /**
     *  Main method to generate a random pyramid and solve it using NaivePyramidSolver.
     */
    public static void main(String[] args) {
        final PyramidGenerator generator = new RandomPyramidGenerator(5, 99);
        final Pyramid pyramid = generator.generatePyramid();

        System.out.println(pyramid);

        final PyramidSolver solver = new NaivePyramidSolver();

        System.out.println("Maximum path sum for this pyramid is :");
        System.out.println(solver.pyramidMaximumTotal(pyramid));

        System.out.println();
    }
}