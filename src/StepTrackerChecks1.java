import java.util.Scanner;

/**
 * Проверки домашней работы после занятия 1.
 * Положи файл в src рядом с Main.java и запусти его main. Сам файл не меняй.
 * Последняя строка вывода: «OK N из 12». Когда все три шага готовы, там «OK 12 из 12».
 */
public class StepTrackerChecks1 {
    static int passed = 0;
    static int total = 0;

    static void check(String name, Object expected, Object actual) {
        total++;
        if (expected.equals(actual)) {
            passed++;
            System.out.println("ok   " + name);
        } else {
            System.out.println("FAIL " + name + ": ждали " + expected + ", получили " + actual);
        }
    }

    public static void main(String[] args) {
        // Шаг 1. readInt: буквы пропускает, число возвращает
        StepTracker first = new StepTracker(new Scanner("abc\n7\n"));
        check("шаг 1: после букв readInt дождался числа", 7, first.readInt("Enter a number: "));
        StepTracker second = new StepTracker(new Scanner("x y 15\n"));
        check("шаг 1: два слова подряд тоже пропущены", 15, second.readInt("Enter a number: "));

        // Шаг 2. MonthData сам хранит и проверяет шаги
        MonthData month = new MonthData();
        check("шаг 2: шаги первого дня сохранены", true, month.setSteps(1, 5000));
        check("шаг 2: getSteps отдаёт то, что сохранили", 5000, month.getSteps(1));
        check("шаг 2: дня 0 нет", false, month.setSteps(0, 100));
        check("шаг 2: дня 31 нет", false, month.setSteps(31, 100));
        boolean negative = month.setSteps(5, -1);
        check("шаг 2: шаги меньше нуля не сохранены", true, !negative && month.getSteps(5) == 0);
        check("шаг 2: день 30 и ноль шагов разрешены", true, month.setSteps(30, 0));

        // Шаг 3. Новые строки статистики
        MonthData empty = new MonthData();
        check("шаг 3: в пустом месяце самого активного дня нет", 0, empty.bestDay());
        MonthData active = new MonthData();
        active.setSteps(3, 12000);
        active.setSteps(5, 12000);
        active.setSteps(11, 10000);
        active.setSteps(30, 9999);
        check("шаг 3: из двух одинаковых дней первый", 3, active.bestDay());
        check("шаг 3: день, где шагов ровно цель, считается", 3, active.goalDays(10000));
        check("шаг 3: сумма за месяц считается по тем же дням", 43999, active.sumStepsFromMonth());

        System.out.println("OK " + passed + " из " + total);
    }
}
