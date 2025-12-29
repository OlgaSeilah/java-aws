package wrappers;

public class Lesson3_2 {
    public static void main(String[] args) {
        Integer x = 10;
        int x1 = 20;
        System.out.println(Integer.max(x, x1));
        System.out.println(Integer.min(x, x1));
        System.out.println(Integer.sum(x, x1));

        System.out.println(Double.NaN);
        System.out.println(Double.POSITIVE_INFINITY);
        System.out.println(Double.NEGATIVE_INFINITY);

        System.out.println(Double.parseDouble("10.5"));

        System.out.println("===== || =======");
        System.out.println(Boolean.logicalAnd(true, false));
        System.out.println(Boolean.logicalAnd(true, true));
        System.out.println(Boolean.logicalAnd(false, false));

        System.out.println("===== || =======");

        System.out.println(Boolean.logicalOr(true, false));
        System.out.println(Boolean.logicalOr(true, true));
        System.out.println(Boolean.logicalOr(false, false));

        System.out.println("===== || =======");

        System.out.println(Boolean.logicalXor(true, false));
        System.out.println(Boolean.logicalXor(true, true));
        System.out.println(Boolean.logicalXor(false, false));

    }
}
