/***
 * вот строка:
 *===
 * "winter42sky7.5java2025task13.125cloud0river19.6code3night88.0sprint12server404.5log2micro0.75flow16build101.01queue9debug0.0001run77alpha5beta2.2gamma300delta0.03omega17theta6.66kappa11lambda0mu9.0sigma123pi3.14phi8chi0.5psi99zeta1000eta7.07iota4nu0.001rho56tau10upsilon2.718hash7index42.42chunk8step15.0node3port8080.0thread9id1001.001retry5timeout30.5rate0limit999.0shift12scale1.25seed0.0002vector6matrix12.0cache256.5buffer1024stream7.77packet1500.0ping20latency3.3fps144.0hz60temp70.5volt12amp2.0watt24.5gain0.8loss1ratio0.333score100.0level7exp2500.25gold9999silver50.5bronze3map2.0zone11rank1.5mode0flag1delta2checksum0.00001"
 *===
 * 1. Вытащить все числа с данной строки
 * 2. Сложить
 * 3. Вывести количество элементов и сумму.
 *====
 * Без regex
 * Я написал, у вас должно получится:
 *===
 * Total numbers: 83    Integer count = 0;
 * Total sum: 30519.92831  Integer sum = 0;
 */

// todo deal with negative numbers
public class Task_1 {

    private static final String stringOriginal = "winter42sky7.5java2025task13.125cloud0river19.6code3night88.0" +
            "sprint12server404.5log2micro0.75flow16build101.01queue9debug0.0001run77alpha5beta2.2gamma300delta0.03o" +
            "mega17theta6.66kappa11lambda0mu9.0sigma123pi3.14phi8chi0.5psi99zeta1000eta7.07iota4nu0.001rho56tau10ups" +
            "ilon2.718hash7index42.42chunk8step15.0node3port8080.0thread9id1001.001retry5timeout30.5rate0limit999.0sh" +
            "ift12scale1.25seed0.0002vector6matrix12.0cache256.5buffer1024stream7.77packet1500.0ping20latency3.3fp" +
            "s144.0hz60temp70.5volt12amp2.0watt24.5gain0.8loss1ratio0.333score100.0level7exp2500.25gold9999silver50.5br" +
            "onze3map2.0zone11rank1.5mode0flag1delta2checksum0.00001";

    private static double sum = 0.0;
    private static int count = 0;
    private static StringBuilder numberTemplate = new StringBuilder("");


    public static void main(String[] args) {


        for (int i = 0; i < stringOriginal.length(); i++) {
            System.out.println("Char before check: " + stringOriginal.charAt(i));

            if (Character.isDigit(stringOriginal.charAt(i)) || stringOriginal.charAt(i) == '.') {
                numberTemplate.append(stringOriginal.charAt(i));

                System.out.println("complete CHAR: " + numberTemplate);
                System.out.println();
            } else {
                System.out.println("Char if not a number: " + stringOriginal.charAt(i));
                System.out.println("Number template: " + numberTemplate);

                if (!numberTemplate.isEmpty()) {
                    countAll();
                }
                numberTemplate.delete(0, numberTemplate.length());
                System.out.println();
            }

            if (i == stringOriginal.length() - 1) {
                if (!numberTemplate.isEmpty()) {
                    countAll();
                }
            }
        }
        System.out.println("Sum of numbers in String: " + sum);
        System.out.println("Count of numbers in String: " + count);
    }

    static void countAll() {
        sum = sum + Double.parseDouble(numberTemplate.toString());
        count += 1;
    }


}