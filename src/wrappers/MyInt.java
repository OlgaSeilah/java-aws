package wrappers;

public class MyInt {
    private int value;

    public MyInt(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;
        MyInt other = (MyInt) obj;
        return value == other.value;

    }

    public static void main(String[] args) {
        MyInt myInt1 = new MyInt(5);
        MyInt myInt2 = new MyInt(5);
        System.out.println(myInt1 == myInt2); // здесь сравнение ссылок на объекты (false)
        System.out.println(myInt1.equals(myInt2)); // здесь сравнение ЗНАЧЕНИЯ как мы его выше описали (true)

        // ==================
        Integer number = 10;
        int number2 = 20;

        printNumberInt(number);
        printNumberInteger(number2);
        // вот тут (аттеншн!!) мы передаем в метод, который работает с Интеджером - инт. А в метод для работы с интами
        // передаем Интеджер. - BOXING & UNBOXING тут срабатывают автоматически

        Integer[] array = {1, 2, 3, 4, 5};
        //printArray(array); //  ошибка компиляции тут!! так как в методе printArray работа с int //todo (читай тут)
        // в рамках работы с МАССИВАМИ автораспаковка и автоупаковка НЕВОЗМОЖНЫ

    }

    public static void printNumberInt(int number) {
        System.out.println("Number is: " + number);
    }

    public static void printNumberInteger(Integer number) {
        System.out.println("Number is: " + number);
    }

    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }

}
