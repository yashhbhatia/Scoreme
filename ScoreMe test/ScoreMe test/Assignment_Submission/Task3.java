// Task3.java
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Task3 {

    public static class BankStatementBatchProcessor {
     
        // FIX: Use AtomicInteger instead of int to ensure thread-safe atomic increments. 
        // The original 'processedCount++' is not atomic (read-modify-write) and causes lost updates 
        // (race conditions) when multiple threads from the thread pool increment it concurrently.
        private AtomicInteger processedCount = new AtomicInteger(0);
     
        public void process(List<StatementRecord> records) throws InterruptedException {
            ExecutorService executor = Executors.newFixedThreadPool(10);
     
            for (StatementRecord record : records) {
                executor.submit(() -> {
                    processRecord(record);
                    // FIX: Use incrementAndGet() for thread-safe incrementation
                    processedCount.incrementAndGet();
                });
            }
            executor.shutdown();
            executor.awaitTermination(5, TimeUnit.MINUTES);
        }
     
        public int getProcessedCount() {
            // FIX: Return the resolved atomic value
            return processedCount.get();
        }
        
        // Dummy method to ensure compilation
        private void processRecord(StatementRecord record) { }
    }
}

// Dummy class to ensure compilation
class StatementRecord { }
