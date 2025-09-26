package com.ncr.test.pyramid;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.data.PyramidGenerator;
import com.ncr.test.pyramid.data.impl.RandomPyramidGenerator;
import com.ncr.test.pyramid.solver.PyramidSolver;
import com.ncr.test.pyramid.solver.impl.YourSolver;

/**
 * TASK:3.
 *  This program demonstrates the use of a Dynamic Programming approach
 *  to compute the maximum path sum in a pyramid.
 *
 * Compared to a naive recursive solver:
 * - Time Complexity is reduced from O(2^n) to O(n^2), making it scalable for larger pyramids.
 * - Space Complexity is optimized using a rolling 1D array (O(n)), preventing stack overflow.
 * - Deterministic, robust, and production-ready for random or large pyramids.
 *
 * This approach ensures fast computation, memory efficiency, and easier testing/maintenance.
 */
public class YourProgram {
    public static void main(String[] args) {
        // let's have bigger data
        final PyramidGenerator generator = new RandomPyramidGenerator(99, 10000);
        final Pyramid pyramid = generator.generatePyramid();
        System.out.println(pyramid);

        final PyramidSolver solver = new YourSolver();

        System.out.println("Maximum path sum for this pyramid is :");
        System.out.println(solver.pyramidMaximumTotal(pyramid));
    }
    
}
