import java.util.Scanner;

public class StepTracker {

    private static final int MONTHS_IN_YEAR = 12;

    Scanner scanner;
    Converter converter = new Converter();

    MonthData[] monthToData = new MonthData[MONTHS_IN_YEAR];
    int goalByStepsPerDay = 10000;

    public StepTracker(Scanner scanner) {
        this.scanner = scanner;

        for (int i = 0; i < monthToData.length; i++) {
            monthToData[i] = new MonthData();
        }
    }

    void addNewNumberStepsPerDay() {
        int month = readInt("Enter the month number (1-12): ");

        if (!isValidMonth(month)) {
            System.out.println("Please enter a month between 1 and 12.");
            return;
        }

        int day = readInt("Enter the day number (1-30): ");
        int numberSteps = readInt("Enter the number of steps: ");

        boolean success = monthToData[month - 1].setSteps(day, numberSteps);

        if (success) {
            System.out.println("Steps saved successfully.");
        } else {
            System.out.println("Invalid day or number of steps.");
        }
    }

    void changeStepGoal() {
        int newGoal = readInt("Enter a new daily step goal: ");

        if (newGoal > 0) {
            goalByStepsPerDay = newGoal;
        } else {
            System.out.println("The daily step goal must be greater than 0.");
        }
        System.out.println("Current daily step goal: " + goalByStepsPerDay);
    }

    void printStatistic() {
        int month = readInt("Enter the month number (1-12): ");

        if (!isValidMonth(month)) {
            System.out.println("Please enter a month between 1 and 12.");
            return;
        }

        MonthData monthData = monthToData[month - 1];

        long totalSteps = monthData.sumStepsFromMonth();
        System.out.println("Total steps: " + totalSteps);

        int maximumSteps = monthData.maxSteps();
        System.out.println("Maximum steps: " + maximumSteps);

        double averageStepsDay = (double) totalSteps / MonthData.DAYS_IN_MONTH;
        System.out.printf("Average daily steps: %.2f%n", averageStepsDay);

        double km = converter.convertToKm(totalSteps);
        long kilocalories = converter.convertToKilocalories(totalSteps);
        System.out.println("Distance: " + km + " km");
        System.out.println("Calories: " + kilocalories + " kcal");

        int bestStreak = monthData.bestSeries(goalByStepsPerDay);
        System.out.println("Best streak: " + bestStreak);

        int bestDay = monthData.bestDay();
        System.out.println("Best day: " + bestDay);

        int goalDays = monthData.goalDays(goalByStepsPerDay);
        System.out.println("Days with goal achieved: " + goalDays);
    }

    boolean isValidMonth(int month) {
        return month >= 1 && month <= MONTHS_IN_YEAR;
    }

    int readInt(String prompt) {
        System.out.println(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Please enter a valid number.");
        }
        return scanner.nextInt();
    }
}

