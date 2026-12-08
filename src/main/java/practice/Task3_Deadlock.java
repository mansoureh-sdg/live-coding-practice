package practice;

import java.io.PrintStream;
import java.math.BigDecimal;

public class Task3_Deadlock {
    public static class WalletService {
        public void transfer(Wallet from, Wallet to, BigDecimal amount) {
            Wallet first = from.id < to.id ? from : to;
            Wallet second = (first == from) ? to : from;
            if (from == to) throw new IllegalArgumentException("Cannot transfer to same wallet");
            if (amount.signum() <= 0) throw new IllegalArgumentException("Amount must be positive");
            synchronized (first) {
                synchronized (second) {
                    if (from.balance.compareTo(amount) < 0) {
                        throw new IllegalStateException("Insufficient amount ");
                    }
                    from.balance = from.balance.subtract(amount);
                    to.balance = to.balance.add(amount);
                }
            }
        }
    }

    public static class Wallet {
        final long id;
        BigDecimal balance;

        public Wallet(long id, BigDecimal balance) {
            this.id = id;
            this.balance = balance;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        for (int run = 0; run <= 5; run++) {
            Wallet ali = new Wallet(2, new BigDecimal("1000"));
            Wallet sara = new Wallet(1, new BigDecimal("1000"));
            WalletService service = new WalletService();
            Thread t1 = new Thread(() -> {
                for (int i = 0; i < 100_000; i++) {
                    service.transfer(ali, sara, new BigDecimal("1000"));
                }
            });
            Thread t2 = new Thread(() -> {
                for (int i = 0; i < 100_000; i++) {
                    service.transfer(sara, ali, new BigDecimal("1000"));
                }
            });
            t1.setDaemon(true);
            t2.setDaemon(true);
            t1.start();
            t2.start();
            t1.join(5000);
            t2.join(5000);

            if (t1.isAlive() || t2.isAlive()) {
                System.out.printf("Run %d: DEADLOCK! threads are stuck  FAIL ❌%n", run);
                continue;
            }
            BigDecimal sum = ali.balance.add(sara.balance);
            boolean ok = sum.compareTo(new BigDecimal("2000")) == 0;
            System.out.printf("Run %d: ali=%s sara=%s total=%s  %s%n",
                    run, ali.balance, sara.balance, sum, ok ? "PASS ✅" : "FAIL ❌");
        }
        System.exit(0);

    }
}

