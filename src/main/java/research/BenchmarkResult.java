package research;

import java.util.Arrays;

public class BenchmarkResult {
    private final int dataSize;
    private final String operation;
    private final String position;
    private final String structure;
    private final double[] repetitions;
    private final double mean;
    private final double median;
    private final double stdDev;

    public BenchmarkResult(int dataSize, String operation, String position,
                           String structure, double[] repetitions) {
        this.dataSize = dataSize;
        this.operation = operation;
        this.position = position;
        this.structure = structure;
        this.repetitions = repetitions.clone();

        double sum = 0;
        for (double v : repetitions) {
            sum += v;
        }
        this.mean = sum / repetitions.length;

        double[] sorted = repetitions.clone();
        Arrays.sort(sorted);
        int m = sorted.length;
        this.median = (m % 2 == 1) ? sorted[m / 2] : (sorted[m / 2 - 1] + sorted[m / 2]) / 2.0;

        double squares = 0;
        for (double v : repetitions) {
            squares += (v - mean) * (v - mean);
        }
        this.stdDev = m > 1 ? Math.sqrt(squares / (m - 1)) : 0.0;
    }

    public int getDataSize() { return dataSize; }

    public String getOperation() { return operation; }

    public String getPosition() { return position; }

    public String getStructure() { return structure; }

    public double[] getRepetitions() { return repetitions.clone(); }

    public double getMean() { return mean; }

    public double getMedian() { return median; }

    public double getStdDev() { return stdDev; }
}