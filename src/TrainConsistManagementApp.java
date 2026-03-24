import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================
 * MAIN CLASS - TrainConsistManagementApp
 * ============================================================
 *
 * Use Case 1: Initialize Train and Display Consist Summary
 *
 * Description:
 * Entry point of Train Consist Management Application.
 *
 * At this stage:
 * - Creates empty train consist
 * - Uses dynamic List
 * - Displays initial bogie count
 * - Prints current train state
 *
 * ============================================================
 */

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Display welcome banner
        System.out.println("=====================================");
        System.out.println("=== Train Consist Management App ===");
        System.out.println("=====================================\n");

        // Create dynamic list to store bogies
        List<String> trainConsist = new ArrayList<>();


        // Display initial state
        System.out.println("Train initialized successfully...");
        System.out.println("Initial Bogie Count : " + trainConsist.size());
        System.out.println("Current Train Consist : " + trainConsist);

        System.out.println("\nSystem ready for operations...");

        trainConsist.add("Sleeper Bogie");
        trainConsist.add("AC Chair Bogie");
        trainConsist.add("First Class Boige");

        System.out.println("\nAfter adding passenger bogies:");
        System.out.println("Total Bogies:" + trainConsist.size());
        System.out.println("Train Consist:"+ trainConsist);
    }
}