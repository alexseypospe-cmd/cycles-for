//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //  Задание 1
        System.out.println("Задание 1");
        int firstFriday = 3;
        for (int i = 1; i <= 31; i++) {
            if (firstFriday >= 1 && firstFriday <= 7)
                if (i == firstFriday || (i - firstFriday) % 7 == 0)
                    System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет.");
        }
        // Задание 2
        System.out.println("Задание 2");
        System.out.println("VER. 1");

        int distanceWhole = 42_195;
        int distanceSegment = 500;
        int distance = 0;
        do {
            System.out.println("Держитесь! Осталось " + (distanceWhole - distance) + " метров");
            distance = distance + distanceSegment;
        } while (distance <= distanceWhole);
        System.out.println("Финиш!");

        System.out.println("VER. 2");
        distanceWhole = 42_195;
        distanceSegment = 500;
        distance = 0;
        for (int i = 0; i <= distanceWhole; i += distanceSegment) {
            distance = distanceWhole - i;
            if (distance > 0) {
                System.out.println("Держитесь! Осталось " + distance + " метров");
            } else {
                System.out.println("Финиш");
            }
        }

        // Задание 3
        System.out.println("Задание 3");

        System.out.println("VER 1");

        int budget = 1000;
        int currentDay = 0;
        while (budget > 0) {
            currentDay++;
            if (currentDay % 5 == 0){
                continue;}
            budget -= 100;
        }
            System.out.println("При оплате : " + (1000 - budget) + " руб. Доступно " + currentDay + " Дней");


        System.out.println("VER 2");

        budget = 1000; //  начальный бюджет
        int totalDays = 0; //  общих дней
        currentDay = 1; // Текущий день

        for (; budget >= 0; currentDay++) {
            if (currentDay % 5 == 0) {
                totalDays++;
            } else {
                budget -= 100;
                if (budget >= 0) {
                    totalDays++;
                }
            }
        }
        System.out.println("При бюджете " + 1000 + " рублей можно припарковаться на " + totalDays + " дней");

        // Задание 4
        System.out.println("Задание 4");

        int month = 0;
        int total = 0;
        while (true) {
            month++;
            total += 15_000;
            if (month % 6 == 0)
            total += total * 0.07;
            if (total >= 12_000_000L)
                break;
        }

            System.out.println("месяц " + month + " начислено " + total);


        // Задание 5
         System.out.println("Задание 5");
        int charge = 20;     // начальный заряд 20%
        int minute = 0;      // счетчик минут
        int overheats = 0;   // счетчик перегревов
        while (charge < 100 && overheats <= 3) {
            minute++;
            charge += 2;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Минута " + minute + ": Перегрев! Зарядка приостановлена на 2 минуты");
                }
            if (overheats >= 3) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                charge += 2;
                break;
                }
            continue;
            }
            if (charge >= 100) {
                charge = 100;
                System.out.println("Устройство полностью заряжено. Текущий заряд: " + charge + " %");
                System.out.println("Время зарядки составило " + minute + " минут");
                
            }

    }
}