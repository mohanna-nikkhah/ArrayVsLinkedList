# Array vs Linked List Benchmark

Java project for the Research Methods course project.

## Requirements
- JDK 23 (as specified in the project document)
- IntelliJ IDEA

## Run in IntelliJ
1. Open the `ArrayVsLinkedList` folder in IntelliJ IDEA.
2. Mark `src/main/java` as Sources Root if IntelliJ does not detect it automatically.
3. Open `research/Main.java`.
4. Run `Main.main()`.

## Experiments
- Data sizes: 1000, 5000, 10000, 50000
- Search: beginning, middle, end, not found
- Insert: beginning, middle, end
- Delete: beginning, middle, end
- Warm-up runs: 3
- Measured repetitions: 10
- Timer: System.nanoTime()

The initial data and structure construction are outside the measured interval.
The array is manually implemented with `int[]`; the linked list is singly linked
and stores only a head reference. No Java ArrayList or LinkedList is used for
the data structures being benchmarked.

Results are printed in the console and exported to:
`results/benchmark_results.csv`

Open the CSV file in Excel to create comparison charts.
