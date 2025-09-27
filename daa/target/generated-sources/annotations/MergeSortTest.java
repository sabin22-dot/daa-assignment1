package org.example.algos;

import org.example.util.Metrics;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;




public class MergeSortTest {
    @Test
    void smallRandomArrays() {
        Random rnd = new Random(1);
        for (int t = 0; t < 50; t++) {
            int n = 1 + rnd.nextInt(2000);
            int[] a = rnd.ints(n, -1_000_000, 1_000_000).toArray();
            int[] b = a.clone();
            Metrics m = new Metrics();
            MergeSort.sort(a, m);
            java.util.Arrays.sort(b);
            assertArrayEquals(b, a);
            assertTrue(m.maxDepth >= 0);
        }
    }
}

