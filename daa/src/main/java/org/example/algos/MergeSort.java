package org.example.algos;

import org.example.util.Metrics;

public class MergeSort {
    private static final int CUTOFF = 24;

    public static void sort(int[] a, Metrics m) {
        m.startTimer();
        int[] buf = new int[a.length];
        if (a.length > 0) m.alloc(a.length);
        sortRec(a, 0, a.length - 1, buf, m);
        m.stopTimer();
    }

    private static void sortRec(int[] a, int lo, int hi, int[] buf, Metrics m) {
        if (hi - lo + 1 <= CUTOFF) {
            InsertionSort.sort(a, lo, hi, m);
            return;
        }
        m.incDepth();
        int mid = (lo + hi) >>> 1;
        sortRec(a, lo, mid, buf, m);
        sortRec(a, mid + 1, hi, buf, m);
        merge(a, lo, mid, hi, buf, m);
        m.decDepth();
    }

    private static void merge(int[] a, int lo, int mid, int hi, int[] buf, Metrics m) {
        int i = lo, j = mid + 1, k = lo;
        System.arraycopy(a, lo, buf, lo, mid - lo + 1);
        int iEnd = mid;
        while (k <= hi) {
            if (i > iEnd)      a[k++] = a[j++];
            else if (j > hi)   a[k++] = buf[i++];
            else {
                m.cmp();
                if (buf[i] <= a[j]) a[k++] = buf[i++];
                else                 a[k++] = a[j++];
            }
        }
    }
}

