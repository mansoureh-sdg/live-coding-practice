package practice;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * TASK 2 (15 min): concurrency bug.
 *
 * 8 ta thread hamzaman record("match-1") ro seda mizanan, har kodoom 10_000 bar.
 * Bayad 80000 chap beshe, vali har bar ye adad-e kamtar va motefavet chap mishe.
 *
 * 1) Chera? (javab-et ro ba comment paeen benevis)
 * 2) Class-e BetCounter ro dorost kon ta hamishe 80000 bede.
 *
 * Ejra: main ro Run kon. Age dorost bashe "PASS" chap mishe.
 */
public class Task2_ThreadSafeCounter {

    // JAVAB-E SOAL 1 (chera ghalat-e?):
    //
    //

    static class BetCounter {
        private final Map<String, Integer> counts = new ConcurrentHashMap<>();
        private final AtomicInteger total = new AtomicInteger(0);

        public void record(String eventId) {
            total.incrementAndGet();
            counts.merge(eventId, 1, Integer::sum);
        }

        public int get(String eventId) {
            return counts.getOrDefault(eventId, 0);
        }

        public int total() {
            return total.get();
        }
    }

    public static void main(String[] args) throws Exception {
        for (int run = 1; run <= 5; run++) {
            BetCounter counter = new BetCounter();
            ExecutorService pool = Executors.newFixedThreadPool(8);
            for (int t = 0; t < 8; t++) {
                pool.submit(() -> {
                    for (int i = 0; i < 10_000; i++) counter.record("match-1");
                });
            }
            pool.shutdown();
            pool.awaitTermination(10, TimeUnit.SECONDS);

            boolean ok = counter.get("match-1") == 80_000 && counter.total() == 80_000;
            System.out.printf("Run %d: get=%d total=%d  %s%n",
                    run, counter.get("match-1"), counter.total(), ok ? "PASS ✅" : "FAIL ❌");
        }
    }
}
