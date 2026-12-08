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
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;

public class FileManager {

    // Desc: Saves an array to a text file (one integer per line)
    // Input: The array to be converted to .txt and file path to be saved at
    // Output: A .txt created at designated file path.
    public static void saveArray(int[] arr, String filePath) throws IOException {
        // Step 1: Make sure the dump location exists.
        createMissingFolder(filePath); // if folder to deposit does not exist, create it
        // Step 2: Write out the array's values into a .txt
        // Creating a buffered writer and using it to write the numbers
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (int num : arr) { // for every number in the array, do the following below:
                bw.write(Integer.toString(num)); // convert and write the int array number to string for .txt.
                bw.newLine(); // go to new line
            }
        }
    }

    // Desc: Loads an array from a text file (one integer per line)
    // Input: The .txt's location in the files
    // Output: A parsed .txt to an array that can be used to analyze
    public static int[] loadArray(String filePath) throws IOException {
        // Creating an array list to store the read integers
        // will use .size function of it to create the correctly sized array
        List<Integer> list = new ArrayList<>(); 
        // Creating a buffered reader and using it to read the numbers
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // Go line by line in the .txt and put into array list.
            while ((line = br.readLine()) != null) { // reading line by line in the .txt file
                if (!line.isEmpty()) {
                    list.add(Integer.parseInt(line)); // store in the array list after reading
                }
            }
        }

        // Turning the array list into an int[]
        int[] arr = new int[list.size()]; // create an array based on the array list's size
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i); // assign all array list's numbers into an array positon
        }
        return arr; // output the array
    }

    //TODO: currently rewites all data in CSV, change to add data
    // Exports all collected BenchmarkResults to a CSV file
    public static void saveCsv(List<DataResults> results, String filePath) throws IOException {
        // Step 1: Make sure the dump location exists.
        createMissingFolder(filePath);
        // Step 2: Write out the array's values into a .txt
        // Creating a buffered writer and using it to write the CSV out
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write(DataResults.getCsvHeader()); // writing out the header of the file
            bw.newLine(); // go to new line
            // for every piece of data that was collected, we will write it below the header
            for (DataResults res : results) {
                bw.write(res.toCsvRow()); // wriitng out results
                bw.newLine(); // go to new line of next results
            }
        }
    }
    public static void createEmptyCSV(String filePath) throws IOException {
        // Step 1: Make sure the dump location exists.
        createMissingFolder(filePath);
        // Step 2: createFile
        // Creating a buffered writer and using it to write the CSV out
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write(DataResults.getCsvHeader()); // writing out the header of the file
            bw.newLine(); // go to new line
        }
    }

    // helper: creates parent folders if they don't exist yet
    private static void createMissingFolder(String filePath) {
        File file = new File(filePath);
        File parent = file.getParentFile(); // going up the directory to find the file's parent
        if (parent != null && !parent.exists()) {
            parent.mkdirs(); // make the directory
        }
    }

    //Desc:deletes a file using the specified directory
    //Input: a director
    //Output: a boolean - true if it deleted a file - false if it could not find a file
    public static boolean deleteFile(Path dir)
    {
        try {
            return Files.deleteIfExists(dir);
        } catch (IOException e) {
            System.err.println("Failed to delete file: " + e.getMessage());
        }
        return false;
    }
}