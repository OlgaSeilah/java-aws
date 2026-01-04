package calc;

import java.math.BigDecimal;
import java.math.BigInteger;

import static java.lang.Integer.parseInt;
import static java.math.BigDecimal.ROUND_HALF_UP;

public class Calculator {

    public static void main(String[] args) {

        System.out.println(sum(getVariables(args)[0], getVariables(args)[1]));
        System.out.println(sub(getVariables(args)[0], getVariables(args)[1]));
        System.out.println(mul(getVariables(args)[0], getVariables(args)[1]));
        System.out.println(div(getVariables(args)[0], getVariables(args)[1]));
        System.out.println(factorial1(21));
        System.out.println(factorial2(21));
    }

    public static int[] getVariables(String[] args) {
        if (args.length != 2) {
            throw new IllegalArgumentException("Wrong number of arguments");
        }

        return new int[]{
                parseInt(args[0]),
                parseInt(args[1])
        };
    }

    public static BigInteger sum(int x, int y) {
        if (x > 0 && y > 0 && x + y < 0) {
            throw new ArithmeticException("The sum of two numbers is out of int boundaries");
        }

        return BigInteger.valueOf(x).add(BigInteger.valueOf(y));
    }

    public static BigInteger sub(int x, int y) {
        return BigInteger.valueOf(x).subtract(BigInteger.valueOf(y));
    }

    public static BigInteger mul(int x, int y) {
        return BigInteger.valueOf(x).multiply(BigInteger.valueOf(y));
    }

    public static BigDecimal div(int x, int y) {
        if (y == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return BigDecimal.valueOf(x).divide(BigDecimal.valueOf(y), 2, ROUND_HALF_UP);
    }

    public static BigInteger factorial1(int x) {
        BigInteger result = new BigInteger("1");
        if (x < 0) {
            throw new ArithmeticException("Factorial of negative number is undefined");
        }

        for (int i = 1; i <= x; i++) {

            result = result.multiply(BigInteger.valueOf(i));
        }

        return result;
    }

    public static long factorial2(int x) {
        long result = 1;
        if (x < 0) {
            throw new ArithmeticException("Factorial of negative number is undefined");
        }
        if (x > 20) {
            throw new ArithmeticException("Factorial of number greater than 20 cannot be calculated in this method");
        }
        for (int i = 1; i <= x; i++) {
            result *= i;
        }

        return result;
    }

}
