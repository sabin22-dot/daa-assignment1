package org.example.util;

public class Metrics {
    public long comparisons = 0;
    public long allocations = 0;
    public int depth = 0;
    public int maxDepth = 0;

    private long tStartNs, tEndNs;

    public void incDepth() { depth++; if (depth > maxDepth) maxDepth = depth; }
    public void decDepth() { depth--; }
    public void cmp() { comparisons++; }
    public void alloc(long n) { allocations += n; }

    public void startTimer() { tStartNs = System.nanoTime(); }
    public void stopTimer()  { tEndNs = System.nanoTime(); }
    public double elapsedMs() { return (tEndNs - tStartNs) / 1_000_000.0; }
}

