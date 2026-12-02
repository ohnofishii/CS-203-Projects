/*
 * Authors: Alessandro Nguyen, [Partner Name]
 * Course: CS203 - Fall 26
 * Project: Project Activity # 2
 * Description: Simple console driver to verify algorithms and generate a sample CSV.
 */
package Project2;

import Project2.Backend.DataResults;
import Project2.Backend.DataRunner;
import Project2.Backend.DataGenerator;

import java.util.Arrays;
import java.util.List;

public class TestMain {
    public static void main(String[] args) {
        DataRunner runner = new DataRunner();

        try {
            // Step 1: Quick verification on a small random array
            int[] testArr = DataGenerator.generateRandom(100);
            int[] expected = Arrays.copyOf(testArr, testArr.length);
            Arrays.sort(expected);

            System.out.println("Running auto-generator...");
            int[] sizes = {100, 1000, 5000, 10000};
            List<DataResults> results = runner.runAutoSuite(sizes, "data/inputs", "data/results.csv");

            System.out.println("Done! Total tests run: " + results.size());
            System.out.println("Saved inputs to data/inputs/ and CSV to data/results.csv");

            // Print the first 10 rows as a quick sanity check
            System.out.println("\nSample Output:");
            System.out.println(DataResults.getCsvHeader());
            for (int i = 0; i < Math.min(10, results.size()); i++) {
                System.out.println(results.get(i).toCsvRow());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}