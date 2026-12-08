package practice;

import java.math.BigDecimal;

/** One bet: who bet, how much money (stake), and the result. */
public record Bet(String id, String userId, BigDecimal stake, String status) {
}
