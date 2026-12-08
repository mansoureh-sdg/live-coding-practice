package practice;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * TASK 1 (10 min): total stake per user.
 *
 * Har user chand ta bet zade. Majmoo-e stake (pool) har user ro hesab kon.
 * Khorooji: Map<userId, majmoo>
 *
 * Nokte: BigDecimal ro ba .add() jam kon, na ba +
 *
 * Ejra: main ro Run kon. Age dorost bashe "PASS" chap mishe.
 */
public class Task1_TotalStake {

    static Map<String, BigDecimal> totalStakePerUser(List<Bet> bets) {
        Map<String, BigDecimal> result = new HashMap<>();
        for (Bet bet : bets) {
            result.merge(bet.userId(),bet.stake(),BigDecimal::add);
        }
//        bets.stream().collect(Collectors.groupingBy
//                (Bet::userId ,
//                 Collectors.reducing(BigDecimal.ZERO , Bet::stake , BigDecimal::add)));
        return result;
    }

    public static Map<String, BigDecimal> getTotalStakePerUser(List<Bet> bets) {
//        Map<String, BigDecimal> result = new TreeMap<>();
//        for (Bet bet : bets) {
//            if (bet.status().equals("LOSS")) {
//                result.merge(bet.userId(), bet.stake(), BigDecimal::add);
//            }
//        }
        return bets.stream()
                .filter(bet -> "LOST".equals(bet.status()))
                .collect(Collectors.toMap(
                        Bet::userId,
                        Bet::stake,
                        BigDecimal::add,
                        TreeMap::new
                ));
//        return result;
    }

    public static void main(String[] args) {
        List<Bet> bets = List.of(
                new Bet("1", "ali", new BigDecimal("10.50"), "WON"),
                new Bet("2", "sara", new BigDecimal("5.00"), "LOST"),
                new Bet("3", "ali", new BigDecimal("2.25"), "OPEN"),
                new Bet("4", "sara", new BigDecimal("3.00"), "LOST"));

//        Map<String, BigDecimal> result = totalStakePerUser(bets);
        Map<String, BigDecimal> result = getTotalStakePerUser(bets);
        System.out.println("Result:   " + result);
        System.out.println("Expected: {ali=12.75, sara=8.00}");

        boolean ok = result.size() == 2
                && result.get("ali") != null && result.get("ali").compareTo(new BigDecimal("12.75")) == 0
                && result.get("sara") != null && result.get("sara").compareTo(new BigDecimal("8.00")) == 0;
        System.out.println(ok ? "PASS ✅" : "FAIL ❌");
    }
}
