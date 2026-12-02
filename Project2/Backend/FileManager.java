/*
* By Jake Escala & Alessandro Nguyen
* CS203
* Fall 26
* Project Activity #2
*/
package Project2.Backend;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    // Desc: Saves an array to a text file (one integer per line)
    // Input: The array to be converted to .txt and file path to be saved at
    // Output: A .txt created at designated file path.
    public static void saveArray(int[] arr, String filePath) throws IOException {
        createFolderIfNeeded(filePath); // if folder to deposit does not exist, create it
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (int num : arr) { // putting a number on every new line
                writer.write(Integer.toString(num));
                writer.newLine();
            }
        }
    }

    // Desc: Loads an array from a text file (one integer per line)
    // Input: The .txt's location in the files
    // Output: A parsed .txt to an array that can be used to analyze
    public static int[] loadArray(String filePath) throws IOException {
        List<Integer> list = new ArrayList<>(); // creating an array list to store the read integers
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();
            while ((line) != null) { // reading line by line in the .txt file
                line = line.trim(); // making sure to not capture any whitespace
                if (!line.isEmpty()) {
                    list.add(Integer.parseInt(line)); // turn the read number in the .txt into a stored number in the array list
                }
            }
        }

        int[] arr = new int[list.size()]; // create an array based on the array list's size
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i); // assign all array list's numbers into an array positon
        }
        return arr; // output the array
    }

    // Exports all collected BenchmarkResults to a CSV file
    public static void saveCsv(List<DataResults> results, String filePath) throws IOException {
        createFolderIfNeeded(filePath);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(DataResults.getCsvHeader());
            writer.newLine();
            for (DataResults res : results) {
                writer.write(res.toCsvRow());
                writer.newLine();
            }
        }
    }

    // Helper: creates parent folders (like "data/inputs") if they don't exist yet
    private static void createFolderIfNeeded(String filePath) {
        File file = new File(filePath);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
    }
}