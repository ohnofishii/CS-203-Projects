/*
* By Jake Escala & Alessandro Nguyen
* CS203
* Fall 26
* Project Activity #2
*/
package Project2.Backend;

import Project2.Algorithms.Search.search; // importing search functions
import Project2.Algorithms.Sort.sort; // importing sort functions

import java.io.IOException; // for java exceptions
import java.util.ArrayList; 
import java.util.Arrays; 
import java.util.List;
import java.util.Random;

public class DataRunner {
    private sort sorter = new sort(); // Create the sort object to call upon sort functions
    private search searcher = new search(); // Create the search object to call upon search functions

    // Creating an array constant for the names of sort and search algorithms. Will be used to utilize switch case statements 
    // (especially during the auto testing portion)

    // MANUAL TESTING STUFF

    // Desc: A function to run the sorting algorithms
    // Input: 1.Requested algorithm to run, the data to use, worse/best/average, path to dump results
    // Output: The data results of requested sorting algorithm to analyze
    public DataResults runSort(String algoName, int[] originalData, String caseType, String saveOutputPath) throws IOException {
        // Clone the array so the original stays untouched for other algorithms
        int[] copy = Arrays.copyOf(originalData, originalData.length); // generate a copy of the original data to not interfere with when sorting through

        long startTime = System.nanoTime(); // start the timer it takes to run algorithm
        switch (algoName) {
            case "Selection Sort":        sorter.selectionSort(copy); break;
            case "Bubble Sort":           sorter.bubbleSort(copy); break;
            case "Optimized Bubble Sort": sorter.optimizedBubbleSort(copy); break;
            case "Insertion Sort":        sorter.insertionSort(copy); break;
            case "Merge Sort":            sorter.mergeSort(copy); break;
            case "Quick Sort":            sorter.quickSort(copy); break;
            case "Heap Sort":             sorter.heapSort(copy); break;
            case null: break;
            default: throw new IllegalArgumentException("Unknown sort: " + algoName);
        }
        long endTime = System.nanoTime(); // switch-case done; end timer

        // Save sorted output if a file path was provided
        if (saveOutputPath != null && !saveOutputPath.isEmpty()) {
            FileManager.saveArray(copy, saveOutputPath);
        }

        return new DataResults(algoName, caseType, copy.length, sorter.getCount(), endTime - startTime, -2);
    }

    // Desc: A function to run the searching algorithms
    // Input: 1.Requested algorithm to run, the data to use, number to find, worst/best/average
    // Output: The data results of requested search algorithm to analyze
    public DataResults runSearch(String algoName, int[] originalData, int target, String caseType) {
        int[] copy = Arrays.copyOf(originalData, originalData.length);

        // Binary search requires a sorted array (sort outside the timer)
        if (algoName.startsWith("Binary")) {
            Arrays.sort(copy); // using built in sort function to utilize a sorted array
        }

        long startTime = System.nanoTime(); // start the timer it takes to run algorithm
        int foundIndex;
        switch (algoName) {
            case "Sequential Search (Iterative)": foundIndex = searcher.sequentialSearch(copy, target); break;
            case "Sequential Search (Recursive)": foundIndex = searcher.sequentialSearchRecursive(copy, target); break;
            case "Binary Search (Iterative)": foundIndex = searcher.binarySearchIterative(copy, target); break;
            case "Binary Search (Recursive)": foundIndex = searcher.binarySearchRecursive(copy, target); break;
            case null:
            default: throw new IllegalArgumentException("Unknown search: " + algoName);
        }
        long endTime = System.nanoTime(); // switch-case statement done; end timer

        return new DataResults(algoName, caseType, copy.length, searcher.getCount(), endTime - startTime, foundIndex);
    }

    // AUTO TESTING STUFF

    // Desc: A function to call to automate running all the test cases
    // Input: The requested array of input sizes to generate data by, the folder to dump the data, the CSV file location to be dumped, a string array of names of sortings or searches
    // Output:
    public List<DataResults> runAutoSuite(int[] sizes, String inputFolder, String csvPath, 
            List<String> sortNames, List<String> sortScenarios,
            List<String> searchNames,List<String> searchScenarios) throws IOException
    {
        List<DataResults> results = new ArrayList<>(); // an array list to store data results

        for (int size : sizes) { // the for-each to apply to all input sized for analysis


            // Generate datasets and save the 3 datasets if used;
            int[] randomArr = DataGenerator.generateRandom(size);
            int[] ascArr = DataGenerator.generateAscending(size);
            int[] descArr = DataGenerator.generateDescending(size);

            // dump the generated data into a .txt if input folder exists
            if (inputFolder != null && !inputFolder.isEmpty()) {
                for(String sortScenario : sortScenarios){
                    switch (sortScenario) {
                        case "RANDOM":
                            FileManager.saveArray(randomArr, inputFolder + "/input_random_" + size + ".txt");
                            break;
                        case "ACENDING":
                            FileManager.saveArray(ascArr, inputFolder + "/input_ascending_" + size + ".txt");
                            break;
                        case "DECENDING":
                            FileManager.saveArray(descArr, inputFolder + "/input_descending_" + size + ".txt");
                            break;
                        default:
                            break;
                    }
                }
            }
            
            // Test all sorting algorithms on all 3 cases
            sort: { 
                if( sortNames == null) break sort;
                for (String sortName : sortNames) {
                    for(String scenarioName : sortScenarios){
                        switch (scenarioName) {
                            case "RANDOM":
                                results.add(runSort(sortName, randomArr, "RANDOM", null));
                                break;
                            case "ASCENDING":
                                results.add(runSort(sortName, ascArr, "ASCENDING", null));
                                break;
                            case "DESCENDING":
                                results.add(runSort(sortName, descArr, "DESCENDING", null));
                                break;
                            default:
                                break;
                        }

                    }
                }
            }

            // run searches tests
            search: {
                //test edgecase
                if ( searchNames == null) break search;
                
                //create variables for array of cases for sequential search
                // Test Sequential Search (Best = first element, Avg = middle, Worst = -1)
                int seqAvgCaseTarget = ascArr[size / 2]; // middle element
                int seqBestCaseTarget = ascArr[0]; // first element
                int searchWorstCaseTarget = -1; // does not exist

                //create variables for array of cases for binary search
                Random rand = new Random();
                int randomIndex = rand.nextInt(size);
                int binaryAvgCaseTarget = ascArr[randomIndex]; // randomly selected element
                int binaryBestCaseTarget = ascArr[size / 2]; // middle element


                for (String name : searchNames) {
                    if(name == null) 
                    { 
                        continue;
                    } 
                    else if( name.equals("Sequential Search (Iterative)") || name.equals("Sequential Search (Recursive)") )
                    {   
                        //run tests for sequential search
                        for(String scenarioName : searchScenarios){
                            switch (scenarioName) {
                                case "BEST":
                                    results.add(runSearch(name, ascArr, seqBestCaseTarget, "BEST"));
                                    break;
                                case "AVERAGE":
                                    results.add(runSearch(name, ascArr, seqAvgCaseTarget, "AVERAGE"));
                                    break;
                                case "WORST":
                                    results.add(runSearch(name, ascArr, searchWorstCaseTarget, "WORST"));
                                    break;
                                default:
                                    break;
                            }
                        }
                    }
                    else
                    {   
                        //run tests for binary search
                        for(String searchName : searchScenarios){
                            switch (searchName) {
                                case "BEST":
                                    results.add(runSearch(name, ascArr, binaryBestCaseTarget, "BEST"));
                                    break;
                                case "AVERAGE":
                                    results.add(runSearch(name, ascArr, binaryAvgCaseTarget, "AVERAGE"));
                                    break;
                                case "WORST":
                                    results.add(runSearch(name, ascArr, searchWorstCaseTarget, "WORST"));
                                    break;
                                default:
                                    break;
                            }
                        }

                    }
                }
            }
        }

        // Export everything to CSV
        if (csvPath != null && !csvPath.isEmpty()) {
            FileManager.saveCsv(results, csvPath);
        }

        //TODO: make the status bar indicator better 
        return results;
    }
}