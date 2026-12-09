package practice;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Task6_EqualsHashCode {
    record Selection(String matchId, String outcome) {


    }

    public static void main(String[] args) {
        Set<Selection> set = new HashSet<>();
        set.add(new Selection("m1", "HOME"));
        set.add(new Selection("m1", "HOME"));
        set.add(new Selection("m1", "AWAY"));
        Map<Selection, BigDecimal> odds = new HashMap<>();
        odds.put(new Selection("m1", "HOME"), new BigDecimal("2.50"));
        BigDecimal found = odds.get(new Selection("m1", "HOME"));
        System.out.println("set size = " + set.size() + " (expected 2)");
        System.out.println("odds     = " + found + " (expected 2.50)");
        System.out.println(set.size() == 2 && found != null ? "PASS ✅" : "FAIL ❌");
    }


}
