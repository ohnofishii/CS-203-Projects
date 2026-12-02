/*
* By Jake Escala & Alessandro Nguyen
* CS203
* Fall 26
* Project Activity #2
*/
package Project2.Backend;

public class DataResults {
    private String algorithmName; // Names are based on the Algorithms folder from search.java & sort.java like quickSort
    private String caseType; // "RANDOM", "ASCENDING", "DESCENDING"
    private int inputSize; // The input size we used to run the algorithm
    private long comparisons; // The number of comparisons it took to complete the algorithm
    private double milliSec; // The time it took to complete the algorithm
    private int searchIndex; // Outputs the index found for search (sorting algorithms will be -2 since there is nothing to output for it)

    // Desc: A constructor to provide the data results based on the parameters given
    // Input: The data result variables previously created above
    // Output: An object for the inputted data to be used in the functions in DataResults.java
    public DataResults(String algorithmName, String caseType, int inputSize,
                           long comparisons, long nanoSec, int searchIndex) {
        this.algorithmName = algorithmName;
        this.caseType = caseType;
        this.inputSize = inputSize;
        this.comparisons = comparisons;
        this.milliSec = nanoSec / 1_000_000.0; // convert the nanosec to millisec
        this.searchIndex = searchIndex;
    }

    // Getters 
    public String getAlgorithmName() { return algorithmName; }
    public String getCaseType() { return caseType; }
    public int getInputSize() { return inputSize; }
    public long getComparisons() { return comparisons; }
    public double getmilliSec() { return milliSec; }
    public int getSearchIndex() { return searchIndex; }
    public static String getCsvHeader() {
        return "Algorithm,CaseType,InputSize,Comparisons,milliSec,SearchIndex";
    }

    // Put the data results into a CSV file row
    public String toCsvRow() {
        return String.format("%s,%s,%d,%d,%.4f,%d",
                algorithmName, caseType, inputSize, comparisons, milliSec, searchIndex);
    }
}