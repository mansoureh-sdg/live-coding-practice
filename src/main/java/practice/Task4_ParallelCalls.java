package practice;

import java.util.concurrent.CompletableFuture;

public class Task4_ParallelCalls {

    static String slowTask(String name) {
        System.out.println("  shoroo: " + name + "   thread=" + Thread.currentThread().getName());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("  tamoom: " + name);
        return name;
    }

    public static void main(String[] args) {

        // ---------- HALAT 1: posht-e sar-e ham (ma'mooli)
        System.out.println("=== HALAT 1: posht-e sar-e ham ===");
        long t1 = System.currentTimeMillis();

        String a = slowTask("A");
        String b = slowTask("B");

        System.out.println("natije: " + a + b + "   zaman: " + (System.currentTimeMillis() - t1) + " ms\n");


        // ---------- HALAT 2: hamzaman (CompletableFuture)
        System.out.println("=== HALAT 2: hamzaman ===");
        long t2 = System.currentTimeMillis();

        CompletableFuture<String> futureA = CompletableFuture.supplyAsync(() -> slowTask("A"));
        CompletableFuture<String> futureB = CompletableFuture.supplyAsync(() -> slowTask("B"));
        System.out.println("  (main montazer namoond, alan inja-st!)");

        String a2 = futureA.join();   // hala sabr kon
        String b2 = futureB.join();

        System.out.println("natije: " + a2 + b2 + "   zaman: " + (System.currentTimeMillis() - t2) + " ms");
    }
}
