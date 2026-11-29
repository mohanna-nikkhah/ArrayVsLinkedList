package research;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class CSVExporter {
    public static void export(BenchmarkResult[] results, Path outputFile) throws IOException {
        Path parent = outputFile.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(outputFile, StandardCharsets.UTF_8)) {
            StringBuilder header = new StringBuilder(
                    "DataSize,Operation,Position,Structure,MeanNs,MedianNs,StdDevNs");
            int reps = results[0].getRepetitions().length;
            for (int i = 1; i <= reps; i++) {
                header.append(",Rep").append(i);
            }
            writer.write(header.toString());
            writer.newLine();

            for (BenchmarkResult result : results) {
                StringBuilder line = new StringBuilder();
                line.append(result.getDataSize()).append(',')
                        .append(result.getOperation()).append(',')
                        .append(result.getPosition()).append(',')
                        .append(result.getStructure()).append(',')
                        .append(fmt(result.getMean())).append(',')
                        .append(fmt(result.getMedian())).append(',')
                        .append(fmt(result.getStdDev()));
                for (double v : result.getRepetitions()) {
                    line.append(',').append(fmt(v));
                }
                writer.write(line.toString());
                writer.newLine();
            }
        }
    }

    private static String fmt(double value) {
        return String.format(Locale.ROOT, "%.2f", value);
    }
}
