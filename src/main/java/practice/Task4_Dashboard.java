package practice;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


public class Task4_Dashboard {

     static String userService() {
        sleep(1000); return "user:ali";
    }

     static String walletService() {
        sleep(1000);
        throw new RuntimeException("wallet is down!");
    }

     static String betService() {
        sleep(3000); return "bets:5";
    }

    static String loadDashboard(ExecutorService executor, long timeoutMs) {
        CompletableFuture<String> userF = CompletableFuture.supplyAsync(Task4_Dashboard::userService, executor)
                .completeOnTimeout("n/a", timeoutMs, TimeUnit.MILLISECONDS)
                .exceptionally(ex -> "n/a");
        ;

        CompletableFuture<String> walletF=CompletableFuture.supplyAsync(Task4_Dashboard::walletService, executor)
                .completeOnTimeout("n/a" , timeoutMs , TimeUnit.MILLISECONDS)
                .exceptionally(ex -> "n/a");;

        CompletableFuture<String> betsF=CompletableFuture.supplyAsync(Task4_Dashboard::betService, executor)
                .completeOnTimeout("n/a" , timeoutMs , TimeUnit.MILLISECONDS)
                .exceptionally(ex -> "n/a");;

         return userF.join() + " | " + walletF.join() + " | " + betsF.join();
    }


    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        long start = System.currentTimeMillis();
        String result;

        result = loadDashboard(executor, 1500);

        long ms = System.currentTimeMillis() - start;
        executor.shutdown();

        System.out.println("Result:   " + result);
        System.out.println("Expected: user:ali | n/a | n/a");
        System.out.println("Time:     " + ms + " ms (bayad zir-e 2000)");
        System.out.println("user:ali | n/a | n/a".equals(result) && ms < 2000 ? "PASS ✅" : "FAIL ❌");
    }

    static void sleep(long ms) {
        try {
            TimeUnit.MILLISECONDS.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}





