package prog6112_practicaltest_dumisanimbele_st10437163_29_september_2025;

class batsmen {
    protected String name;
    protected int[] scores; // scores for batsmen

    public batsmen(String name, int[] scores) {
        this.name = name;
        this.scores = scores;
    }

    public double calculateAverage() {
        if (scores == null || scores.length == 0) return 0.0;
        int sum = 0;
        for (int m : scores) {
            sum += m;
        }
        return (double) sum / scores.length;
    }

    public String getName() {
        return name;
    }

    public int[] getScores() {
        return scores;
    }
}

class ResultProcessor extends batsmen {
    public ResultProcessor(String name, int[] marks) {
        super(name, marks);
    }
}

public class Question1 {

    private static final String[] NAMES = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
    private static final String[] STADIUMS = {"KINGSMEAD", "ST GEORGES", "WANDERERS"};

    public static void main(String[] args) {
        int[][] batsmen2D = {
            {5000, 3500, 6200}, // Jacques Kallis
            {3800, 3700, 5000}, // Hashim Amla
            {4200, 3900, 5200}, // AB de Villiers
        };

        ResultProcessor[] batsmen = new ResultProcessor[NAMES.length];
        for (int i = 0; i < NAMES.length; i++) {
            batsmen[i] = new ResultProcessor(NAMES[i], batsmen2D[i]);
        }

        bubbleSortByAverageDescending(batsmen);
        printResults(batsmen, batsmen2D);
    }

    public static void bubbleSortByAverageDescending(ResultProcessor[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                double avgCurrent = arr[j].calculateAverage();
                double avgNext = arr[j + 1].calculateAverage();
                if (avgCurrent < avgNext) {
                    ResultProcessor temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static void printResults(ResultProcessor[] batsmen, int[][] batsmen2D) {
        System.out.println("SA CRICKETER APPLICATION");
        System.out.println("--------------------------------------------------");

        // Print input values
        for (int i = 0; i < batsmen2D.length; i++) {
            for (int j = 0; j < batsmen2D[i].length; j++) {
                System.out.printf("Enter the number runs scored by %s at %s: %d\n",
                    NAMES[i], STADIUMS[j], batsmen2D[i][j]);
            }
        }

        System.out.println("--------------------------------------------------");
        System.out.println("RUNS SCORED REPORT");
        System.out.println("--------------------------------------------------\n");

        // Print runs scored per batsman per stadium
        for (int i = 0; i < batsmen2D.length; i++) {
            for (int j = 0; j < batsmen2D[i].length; j++) {
                System.out.printf("%s runs scored at %s: %d\n", NAMES[i], STADIUMS[j], batsmen2D[i][j]);
            }
            System.out.println();
        }

        System.out.println("--------------------------------------------------");
        System.out.println("TOTAL RUNS AT STADIUM");
        System.out.println("--------------------------------------------------\n");

        // Calculate and print total runs per stadium
        for (int j = 0; j < STADIUMS.length; j++) {
            int total = 0;
            for (int i = 0; i < batsmen2D.length; i++) {
                total += batsmen2D[i][j];
            }
            System.out.printf("%-12s %d\n", STADIUMS[j], total);
        }
    }
}