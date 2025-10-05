public class Main {
    public static void main(String[] args) {
        // задача 1

        System.out.println("Задача 1");
        for (int a = 1; a <= 10; a++)
            System.out.println(a);
        // задача 2

        System.out.println("Задача 2");
        for (int a = 10; a >= 1; a--)
            System.out.println(a);
        // задание 3

        System.out.println("Задание 3");
        for (int a = 0; a < 17; a = a + 2)
            System.out.println(a);
        // задание 4

        System.out.println("Задание 4");
        for (int a = 10; a >= -10; a--)
            System.out.println(a);
        // задание 5

        System.out.println("Задание 5");
        for (int a = 1904; a <= 2096; a = a + 4)
            System.out.println(a);
        // задание 6

        System.out.println("Задание 6");
        for (int a = 7; a <= 98; a = a + 7)
            System.out.println(a);
        // задание 7

        System.out.println("Задание 7");
        for (int a = 1; a <= 512; a = a * 2)
            System.out.println(a);
        // задание 8

        System.out.println("Задание 8");
        int contribution = 29000;
        int total = 0;
        for (int i = 1; i <= 12; i++) {
            total = total + contribution;
            System.out.println("Месяц " + i + " , сумма накоплений равна " + total);
        }
        // задание 9

        System.out.println("Задание 9");
        contribution = 29000;
        total = 0;
        for ( int i = 1 ; i <= 12; i++ ) {
            total = total + total / 100;
            total = total + contribution;
            System.out.println("Месяц " + i + " , сумма накоплений равна " + total);
        }
        // Задание 10

        System.out.println("Задание 10");
        int factor = 2;
        for (int i = 1; i <= 10; i++ ){
            total = factor * i;
            System.out.println(factor + "*" + i + "=" + total);
        }



        }
    }
