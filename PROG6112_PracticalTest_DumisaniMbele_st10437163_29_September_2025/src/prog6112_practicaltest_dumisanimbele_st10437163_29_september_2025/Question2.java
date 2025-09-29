package prog6112_practicaltest_dumisanimbele_st10437163_29_september_2025;


import java.util.Scanner;

// Base class to store batsman information
class Cricket {

    protected String batsmanName;

    protected String stadiumName;

    protected int totalRuns;

    // Constructor to initialize batsman details
    public Cricket(String batsmanName, String stadiumName, int totalRuns) {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.totalRuns = totalRuns;
    }
}

// Subclass that extends Cricket and adds a report method
class CricketRunsScored extends Cricket {
    // Constructor passes values to the base class
    public CricketRunsScored(String batsmanName, String stadiumName, int totalRuns) {
        super(batsmanName, stadiumName, totalRuns);
    }

    // Method to print batsman details in a report format
    public void printReport() {
        System.out.println("Batsman Name: " + batsmanName);
        System.out.println("Stadium Name: " + stadiumName);
        System.out.println("Total Runs Scored: " + totalRuns);
        System.out.println("-----------------------------");
    }
}


public class Question2 {
    public static void main(String[] args) {
        //read input from user
        Scanner input = new Scanner(System.in);

        // Ask user for the number of batsmen to enter
        System.out.print("Enter number of batsmen: ");
        int n = input.nextInt();
        input.nextLine();

        // Array to store CricketRunsScored objects
        CricketRunsScored[] batsmen = new CricketRunsScored[n];

        // Loop to get batsman details from user
        for (int i = 0; i < n; i++) {
            System.out.print("Enter batsman name: ");
            String name = input.nextLine();

            System.out.print("Enter stadium name: ");
            String stadium = input.nextLine();

            System.out.print("Enter total runs: ");
            int runs = input.nextInt();
            input.nextLine();

            // Create CricketRunsScored object and store in array
            batsmen[i] = new CricketRunsScored(name, stadium, runs);
        }

        // Print report for each batsman entered
        System.out.println("\nBatsmen Report:");
        for (CricketRunsScored b : batsmen) {
            b.printReport();
        }
    }
}