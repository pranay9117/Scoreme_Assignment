import java.util.concurrent.atomic.AtomicInteger;

public class BankStatementBatchProcessor {

    // FIX: The bug is a race condition. The '++' operator is not atomic (read-modify-write),
    // FIX: causing lost increments when multiple threads execute it simultaneously.
    // FIX: Changed primitive 'int' to 'AtomicInteger' to guarantee thread-safe counting.
    private AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records) {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);
                // FIX: Replaced non-atomic '++' with thread-safe atomic increment.
                processedCount.incrementAndGet();      // <-- inconsistent in production
            });
        }
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.MINUTES);
    }

    public int getProcessedCount() {
        // FIX: Extract and return the underlying primitive int value.
        return processedCount.get();
    }
}