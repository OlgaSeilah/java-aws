package wrappers;

import java.math.BigDecimal;
import java.math.BigInteger;

public class BigAppl {
    public static void main(String[] args) {
        // есть типы данных, не имеющие фиксированного размера:
        BigInteger bi = new BigInteger("123");// принимает любое значение в виде String
        System.out.println(bi);
        BigDecimal bid = new BigDecimal("20."); // конструктор принимает ТОЛЬКО строку, содержащую число. но сюда можно число с плав-й точкой
        System.out.println(bid);
        System.out.println(bid.add(bid));
        System.out.println(bi.add(bi));
    }
}
