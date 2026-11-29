package research;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        BenchmarkRunner runner = new BenchmarkRunner();
        BenchmarkResult[] results = runner.runAll();

        System.out.println(String.format(Locale.ROOT,
                "Approx. cost of one timer start/end pair (included in every value): %.2f ns", runner.getTimerOverhead()));
        System.out.println();
        printResults(results);

        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path output = Path.of("results", "benchmark_results_" + stamp + ".csv");
        try {
            CSVExporter.export(results, output);
            System.out.println();
            System.out.println("CSV file created: " + output.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Could not write CSV file: " + e.getMessage());
        }
    }

    private static void printResults(BenchmarkResult[] results) {
        System.out.printf(Locale.ROOT, "%-10s %-10s %-12s %-12s %12s %12s %12s%n",
                "DataSize", "Operation", "Position", "Structure", "Mean(ns)", "Median(ns)", "StdDev(ns)");
        System.out.println("-".repeat(86));

        for (BenchmarkResult result : results) {
            System.out.printf(Locale.ROOT, "%-10d %-10s %-12s %-12s %12.2f %12.2f %12.2f%n",
                    result.getDataSize(),
                    result.getOperation(),
                    result.getPosition(),
                    result.getStructure(),
                    result.getMean(),
                    result.getMedian(),
                    result.getStdDev());
        }
    }
}
