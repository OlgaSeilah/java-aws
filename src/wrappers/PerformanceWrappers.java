package wrappers;

import java.util.Random;

public class PerformanceWrappers {
    public static void main(String[] args) {
        int size = 1_000_000;

        int[] array = fillArray(size, -1000, 1000);
        Integer[] array2 = fillArray((Integer) size, -1000, 1000);

        int sum = 0;

        System.out.println("?????? " + array[1]);
        long start = System.nanoTime();
        for (Integer integer : array2) {
            sum =+ integer;
        }

        System.out.println("Time Integer is " + (System.nanoTime() - start) / 1000);

        start = System.nanoTime();
        for (int i : array2) {
            sum =+ i;
        }
        System.out.println("Time int is " + (System.nanoTime() - start) / 1000);
    }

    public static int[] fillArray(int size, int min, int max) {
        int[] temp = new int[size];
        Random r = new Random();
        for (int i = 0; i < temp.length; i++) {
            temp[i] = r.nextInt(min, max+1);
        }
        return temp;
    }

    public static Integer[] fillArray(Integer size, int min, int max) {
        Integer[] temp = new Integer[size];
        Random r = new Random();
        for (int i = 0; i < temp.length; i++) {
            temp[i] = r.nextInt(min, max+1);
        }
        return temp;
    }
}
