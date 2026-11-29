package research;

public class BenchmarkRunner {
    private static final int[] DATA_SIZES = {1000, 5000, 10000, 50000};

    private static final int REPETITIONS = 10;

    private static final int INNER_OPERATIONS = 200;


    private static final int WARM_UP_PASSES = 10;
    private static final int WARM_UP_REPETITIONS = 2;
    private static final int WARM_UP_INNER_OPERATIONS = 100;

    private static final int TOTAL_RESULTS = 80;
    private static final int INSERTED_VALUE = -10;

    private enum Op { SEARCH, INSERT, DELETE }

    private static volatile int blackhole;

    private double timerOverhead;
    private int caseCounter = 0;

    public BenchmarkResult[] runAll() {
        timerOverhead = calibrateTimerOverhead();

        for (int pass = 0; pass < WARM_UP_PASSES; pass++) {
            for (int n : DATA_SIZES) {
                runSize(n, null, null);
            }
        }

        BenchmarkResult[] results = new BenchmarkResult[TOTAL_RESULTS];
        int[] resultIndex = {0};
        for (int n : DATA_SIZES) {
            runSize(n, results, resultIndex);
        }
        return results;
    }

    public double getTimerOverhead() {
        return timerOverhead;
    }

    private int[] createData(int n) {
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = i * 2;
        }
        return values;
    }


    private void runSize(int n, BenchmarkResult[] results, int[] resultIndex) {
        int[] data = createData(n);
        DataStructure array = new IntArrayStructure(data, n + 1);
        DataStructure list = new SinglyLinkedList(data);

        boolean measured = results != null;
        int reps = measured ? REPETITIONS : WARM_UP_REPETITIONS;
        int inner = measured ? INNER_OPERATIONS : WARM_UP_INNER_OPERATIONS;

        String[] searchPositions = {"Beginning", "Middle", "End", "NotFound"};
        int[] searchTargets = {data[0], data[n / 2], data[n - 1], -1};
        for (int i = 0; i < searchPositions.length; i++) {
            runCase(results, resultIndex, n, "Search", searchPositions[i], Op.SEARCH,
                    0, searchTargets[i], array, list, reps, inner);
        }

        String[] insertPositions = {"Beginning", "Middle", "End"};
        int[] insertIndexes = {0, n / 2, n};
        for (int i = 0; i < insertPositions.length; i++) {
            runCase(results, resultIndex, n, "Insert", insertPositions[i], Op.INSERT,
                    insertIndexes[i], 0, array, list, reps, inner);
        }

        int[] deleteIndexes = {0, n / 2, n - 1};
        for (int i = 0; i < insertPositions.length; i++) {
            runCase(results, resultIndex, n, "Delete", insertPositions[i], Op.DELETE,
                    deleteIndexes[i], 0, array, list, reps, inner);
        }
    }

    private void runCase(BenchmarkResult[] results, int[] resultIndex, int n,
                         String operation, String position, Op op, int index, int target,
                         DataStructure array, DataStructure list, int reps, int inner) {

        boolean arrayFirst = (caseCounter++ % 2 == 0);
        double[] arrayValues;
        double[] listValues;
        if (arrayFirst) {
            arrayValues = measure(array, op, index, target, reps, inner);
            listValues = measure(list, op, index, target, reps, inner);
        } else {
            listValues = measure(list, op, index, target, reps, inner);
            arrayValues = measure(array, op, index, target, reps, inner);
        }

        if (results != null) {
            results[resultIndex[0]++] = new BenchmarkResult(n, operation, position, "Array", arrayValues);
            results[resultIndex[0]++] = new BenchmarkResult(n, operation, position, "LinkedList", listValues);
        }
    }

    private double[] measure(DataStructure s, Op op, int index, int target, int reps, int inner) {
        double[] values = new double[reps];

        for (int r = 0; r < reps; r++) {
            long total = 0;
            for (int k = 0; k < inner; k++) {
                switch (op) {
                    case SEARCH: {
                        long start = System.nanoTime();
                        int result = s.search(target);
                        long end = System.nanoTime();
                        blackhole = result;
                        total += end - start;
                        break;
                    }
                    case INSERT: {
                        long start = System.nanoTime();
                        s.insert(index, INSERTED_VALUE);
                        long end = System.nanoTime();
                        total += end - start;
                        s.delete(index);
                        break;
                    }
                    case DELETE: {
                        long start = System.nanoTime();
                        int removed = s.delete(index);
                        long end = System.nanoTime();
                        total += end - start;
                        blackhole = removed;
                        s.insert(index, removed);
                        break;
                    }
                }
            }
            values[r] = (double) total / inner;
        }
        return values;
    }

    private double calibrateTimerOverhead() {
        int calls = 2_000_000;
        long total = 0;
        for (int i = 0; i < calls; i++) {
            long start = System.nanoTime();
            long end = System.nanoTime();
            total += end - start;
        }
        return (double) total / calls;
    }
}
