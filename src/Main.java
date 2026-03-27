import java.math.BigInteger;

public class Main { public static void main(String[] args) {
    //Because the value is too long for a long, I use BigInteger
    BigInteger factorial = BigInteger.ONE;
    for (int i = 2; i <= 100; i++) {
        factorial = factorial.multiply(BigInteger.valueOf(i));
    }
    String result = factorial.toString(); int sum = 0; for (char c : result.toCharArray())
    { sum += c - '0'; } System.out.println("Sum of digits of 100! = " + sum);
    }
}