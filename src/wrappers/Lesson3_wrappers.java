package wrappers;

public class Lesson3_wrappers {

    public static void main(String[] args) {
        // каждый примитив имеет свою "копию" - обертку.


        /***
         * Коллекции работают ТОЛЬКО со ссылочными типами данных. хранят только ссылки на объекты
         * Нельзя хранить в коллекции int, но можно - Integer
         * */


        Integer x = 1; // сущ-т автораспаковка и автозапаковка
        Boolean y = true;  // нужны для расширения функциональности.
        System.out.println(x);
        System.out.println(y);

        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Integer.SIZE);
        System.out.println(Integer.BYTES);


        boolean bool = Boolean.parseBoolean("TRue"); // всё, что TRUE - это true, все остальное - false
        System.out.println(bool);

        bool = Boolean.parseBoolean("1"); // тут FALSE тк эта строка не РАВНА тексту tue
        System.out.println(bool);
    }
}
