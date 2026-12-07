/*
* By Jake Escala & Alessandro Nguyen
* CS203
* Fall 26
* Project Activity #2
*/

package Project2.GUI;

// adding functions for analysis and handling files
import Project2.Backend.DataResults;
import Project2.Backend.DataRunner;
import Project2.Backend.DataGenerator;
import Project2.Backend.FileManager;

// javaFX functions to be able to interact
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ToggleButton;

// javaFX plotting out a graph
import javafx.scene.chart.XYChart;

// basic required java functions
import java.io.File;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class MainController {

    private DataRunner runner = new DataRunner();
    private final String USER_FILES_DIR = "data/user_files";
    private final String CSV_FILES_DIR = "data/CSV_files";
    private final String SORTED_FILES_DIR = "data/sorted_files";

    @FXML
    private ToggleGroup SortOrSearch;

    @FXML
    private Button Tab1ButtonAction;

    @FXML
    private Button Tab1ButtonAction2;

    @FXML
    private ListView<String> Tab1ListViewCSVFiles;

    @FXML
    private ListView<String> Tab1ListViewUserFiles;

    @FXML
    private Spinner<Integer> Tab1SpinnerMaxVal;

    @FXML
    private Spinner<Integer> Tab1SpinnerNumOfNum;

    @FXML
    private TextArea Tab1TextAreaFileViewer;

    @FXML
    private TextField Tab1TextFieldFileName;

    @FXML
    private TextField Tab1TextFieldFileNameCSV;

    @FXML
    private Button Tab2ButtonAction;

    @FXML
    private CheckBox Tab2CheckBoxBubble;

    @FXML
    private CheckBox Tab2CheckBoxHeap;

    @FXML
    private CheckBox Tab2CheckBoxInsertion;

    @FXML
    private CheckBox Tab2CheckBoxMerge;

    @FXML
    private CheckBox Tab2CheckBoxOptimizedBubble;

    @FXML
    private CheckBox Tab2CheckBoxQuick;

    @FXML
    private CheckBox Tab2CheckBoxSelection;

    @FXML
    private ListView<String> Tab2ListViewCSVFiles;

    @FXML
    private ListView<String> Tab2ListViewUserFiles;

    @FXML
    private TextArea Tab2TextAreaFileViewer;

    @FXML
    private TextField Tab2TextFieldFileName;

    @FXML
    private TextField Tab2TextFieldFileNameCSV;

    @FXML
    private Button Tab3ButtonAction;

    @FXML
    private CheckBox Tab3CheckBoxBubble;

    @FXML
    private CheckBox Tab3CheckBoxHeap;

    @FXML
    private CheckBox Tab3CheckBoxInsertion;

    @FXML
    private CheckBox Tab3CheckBoxMerge;

    @FXML
    private CheckBox Tab3CheckBoxOptimizedBubble;

    @FXML
    private CheckBox Tab3CheckBoxQuick;

    @FXML
    private CheckBox Tab3CheckBoxSelection;

    @FXML
    private ListView<String> Tab3ListViewCSVFiles;

    @FXML
    private Spinner<Integer> Tab3SpinnerMax;

    @FXML
    private Spinner<Integer> Tab3SpinnerMaxVal;

    @FXML
    private Spinner<Integer> Tab3SpinnerMin;

    @FXML
    private Spinner<Integer> Tab3SpinnerNumOfTests;

    @FXML
    private TextArea Tab3TextAreaFileViewer;

    @FXML
    private TextField Tab3TextFieldFileNameCSV;

    @FXML
    private ListView<String> Tab4ListViewCSVFiles;

    @FXML
    private ListView<String> Tab4ListViewUserFiles;

    @FXML
    private ListView<String> Tab4ListViewUserOutput;

    @FXML
    private ListView<String> Tab5ListViewCSVFiles;

    @FXML
    private LineChart<Number, Number> TabGraphLineChart;

    @FXML
    private ToggleButton TabGraphsToggle;
    
    @FXML
    private Button TabSearchButtonAction;

    @FXML
    private CheckBox TabSearchCheckBoxBinary;

    @FXML
    private CheckBox TabSearchCheckBoxBinaryRec;

    @FXML
    private CheckBox TabSearchCheckBoxSequential;

    @FXML
    private CheckBox TabSearchCheckBoxSequentialRec;

    @FXML
    private ListView<String> TabSearchListViewCSVFiles;

    @FXML
    private ListView<String> TabSearchListViewUserFiles;

    @FXML
    private Spinner<Integer> TabSearchSpinnerTarget;

    @FXML
    private TextArea TabSearchTextAreaFileViewer;

    @FXML
    private TextField TabSearchTextFieldFileName;

    @FXML
    private TextField TabSearchTextFieldFileNameCSV;

    @FXML
    private ProgressBar progressBar;

    @FXML
    private Label statusLabel;

    // Graphing results
    @FXML
    private ComboBox<String> ComboBoxAlgo;
    
    @FXML
    private CheckBox chkBoxAsc;

    @FXML
    private CheckBox chkBoxDesc;

    @FXML
    private CheckBox chkBoxRand;

    // on action functions to use for updating the list view to autofill text box
    @FXML
    private void tab2UserFileClick() { copyFileName(Tab2ListViewUserFiles, Tab2TextFieldFileName); }
    @FXML
    private void tab2CsvClick() { copyFileName(Tab2ListViewCSVFiles, Tab2TextFieldFileNameCSV); }
    @FXML
    private void searchTabUserFileClick() { copyFileName(TabSearchListViewUserFiles, TabSearchTextFieldFileName); }
    @FXML
    private void searchTabCsvClick() { copyFileName(TabSearchListViewCSVFiles, TabSearchTextFieldFileNameCSV); }
    @FXML
    private void tab3CsvClick() { copyFileName(Tab3ListViewCSVFiles, Tab3TextFieldFileNameCSV); }

    @FXML
    public void initialize() {
        // Set up Tab 1 Spinners (min, max, initialValue, step)
        Tab1SpinnerMaxVal.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000_000, 10_000, 100));
        Tab1SpinnerNumOfNum.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(2, 100_000_000, 1_000, 100));

        /* 
        // Set up Tab search Spinners
        TabSearchSpinnerTarget.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000_000, 1, 1));
        */

        // Set up Tab 3 Spinners
        Tab3SpinnerMin.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99_999_999, 10, 100));
        Tab3SpinnerMax.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000_000, 1_000, 100));
        Tab3SpinnerNumOfTests.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000, 100, 100));
        Tab3SpinnerMaxVal.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(2, 100_000_000, 1_000, 100));

        // Listen for user clicking on buttons
        Tab1ButtonAction.setOnAction(event -> createFileButton());
        Tab2ButtonAction.setOnAction(event -> createTestFile());
        TabSearchButtonAction.setOnAction(event -> createFileButtonSearch());
        Tab3ButtonAction.setOnAction(event -> autoTestCreateFileButton());
        TabGraphsToggle.setOnAction(event -> TabGraphsToggleAction());
        ComboBoxAlgo.setOnAction(event -> plotGraph());

        // Graph stuff
        // Populate the algorithm dropdown and pick a default
        ComboBoxAlgo.getItems().addAll(
        "Insertion Sort",
        "Selection Sort",
        "Bubble Sort",
        "Optimized Bubble Sort",
        "Merge Sort",
        "Quick Sort",
        "Heap Sort",
        "Sequential Search (Iterative)",
        "Sequential Search (Recursive)",
        "Binary Search (Iterative)",
        "Binary Search (Recursive)");
        ComboBoxAlgo.getSelectionModel().selectFirst();

        // start with all 3 cases checked so the graph shows immediately
        chkBoxAsc.setSelected(true);
        chkBoxRand.setSelected(true);
        chkBoxDesc.setSelected(true);

        // Prevent lag when toggling between Time and Basic Operations
        TabGraphLineChart.setAnimated(false);

        refreshFileLists(); // update the list view to show current files when booting up the GUI
        statusLabel.setText("Status: Ready"); // indicate that GUI is ready to be used
    }

    // Tab 3: auto test
    @FXML
    private void autoTestCreateFileButton() {
        try {
            
            //get name of file from user
            String name = Tab3TextFieldFileNameCSV.getText().trim();

            if (name.isEmpty()) {
                statusLabel.setText("Status: Enter a file name first.");
                return;
            }

            statusLabel.setText("Status: Running automated suite...");

            //collect and store the sizes for each test case
            int[] sizes;
            {
                int numOfTests = Tab3SpinnerNumOfTests.getValue();
                if (numOfTests == 1)
                    {
                        sizes = new int[]{Tab3SpinnerMax.getValue()};
                    }
                else
                    {
                        sizes = new int[numOfTests];
                        int min = Tab3SpinnerMin.getValue();
                        int max = Tab3SpinnerMax.getValue();
                        int increment = (max - min) / (numOfTests - 1);
                        for (int i = 0; i < sizes.length; i++) {
                            sizes[i] = min + (increment * i);
                        }
                
                }
            }

            List<DataResults> results = runner.runAutoSuite(sizes, "data/inputs/", CSV_FILES_DIR + "/" + name + ".csv");

            StringBuilder output = new StringBuilder();
            output.append("Automated Suite Complete! Saved to ").append(CSV_FILES_DIR + "/" + name).append("\n");
            output.append("Total tests run: ").append(results.size()).append("\n\n");
            output.append(DataResults.getCsvHeader()).append("\n");

            for (DataResults res : results) {
                output.append(res.toCsvRow()).append("\n");
            }

            Tab3TextAreaFileViewer.setText(output.toString());
            refreshFileLists();
            progressBar.setProgress(1.0);
            statusLabel.setText("Status: Auto suite complete.");
        } catch (IOException e) {
            statusLabel.setText("Status: Error running auto suite - " + e.getMessage());
            e.printStackTrace();
        }
    }


    //creates the CSV file based on if sorting or searching is applied
    @FXML
    void createCSVButton(ActionEvent event) {
        //use radio button to get selected type
        RadioButton selectedRadio = (RadioButton) SortOrSearch.getSelectedToggle();
        String buttonText = selectedRadio.getText();

        //get baseName from textField
        String baseName = Tab1TextFieldFileNameCSV.getText().trim();
        if (baseName.isEmpty()) {
            statusLabel.setText("Status: Enter a file name first.");
            return;
        }

        try {
            StringBuilder log = new StringBuilder();

            //append sorting or searching based on selection
            String fileName;
            if( buttonText.equals("Sorting"))
                fileName = baseName + "_Sorting" + ".csv";
            else
                fileName = baseName + "_Searching" + ".csv";

            String fullPath = CSV_FILES_DIR + "/" + fileName;
            //create the file with header
            FileManager.createEmptyCSV(fullPath);
            
            log.append("Created: ").append(fullPath);
            
            //send output for user
            Tab1TextAreaFileViewer.setText(log.toString());
            refreshFileLists();
            progressBar.setProgress(1.0);
            statusLabel.setText("Status: File(s) created.");
        } catch (IOException e) {
            statusLabel.setText("Status: Error saving file - " + e.getMessage());
            e.printStackTrace();
        }

    }

        // creating a test file
    @FXML
    private void createFileButton() {
        //get size of array based on spinner
        int count = Tab1SpinnerNumOfNum.getValue();
        String baseName = Tab1TextFieldFileName.getText().trim();

        if (baseName.isEmpty()) {
            statusLabel.setText("Status: Enter a file name first.");
            return;
        }

        try {
            StringBuilder log = new StringBuilder();

            String fileName = baseName + ".txt";

            String fullPath = USER_FILES_DIR + "/" + fileName;

            //generate data and save to file
            int[] data = DataGenerator.generateRandom(count);
            FileManager.saveArray(data, fullPath);

            log.append("Created: ").append(fullPath)
                    .append(" (").append(count).append(" numbers)\n");

            //send output for user
            Tab1TextAreaFileViewer.setText(log.toString());
            refreshFileLists();
            progressBar.setProgress(1.0);
            statusLabel.setText("Status: File(s) created.");
        } catch (IOException e) {
            statusLabel.setText("Status: Error saving file - " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    void createFileButtonSearch() {
        //get file name from user input
        String fileName = TabSearchTextFieldFileName.getText().trim();
        if (fileName.isEmpty()) {
            statusLabel.setText("Status: Select or enter a file name.");
            return;
        }

        //get selected searching algorithms
        List<String> selectedSorts = new ArrayList<>();
        if (TabSearchCheckBoxSequential.isSelected())
            selectedSorts.add("Sequential Search (Iterative)");
        if (TabSearchCheckBoxSequentialRec.isSelected())
            selectedSorts.add("Sequential Search (Recursive)");
        if (TabSearchCheckBoxBinary.isSelected())
            selectedSorts.add("Binary Search (Iterative)");
        if (TabSearchCheckBoxBinaryRec.isSelected())
            selectedSorts.add("Binary Search (Recursive)");

        if (selectedSorts.isEmpty()) {
            statusLabel.setText("Status: Check at least one algorithm.");
            return;
        }

        try {
            int[] data = FileManager.loadArray(SORTED_FILES_DIR + "/" + fileName);
            StringBuilder output = new StringBuilder();
            output.append("Results for ").append(fileName).append(" (n = ").append(data.length).append(")\n");
            output.append("------------------------------------------------------------\n");

            for (String algo : selectedSorts) {
                DataResults res = runner.runSearch(algo, data, TabSearchSpinnerTarget.getValue(), null);
                output.append(String.format("%-22s | Comparisons: %-10d | Time: %.4f ms\n",
                        res.getAlgorithmName(), res.getComparisons(), res.getmilliSec()));
            }

            TabSearchTextAreaFileViewer.setText(output.toString());
            progressBar.setProgress(1.0);
            statusLabel.setText("Status: Tests complete.");
        } catch (IOException e) {
            statusLabel.setText("Status: Could not load file - " + e.getMessage());
            e.printStackTrace();
        }

        //TODO: add output to csvFile
    }

    // Tab 2: using a test file
    @FXML
    private void createTestFile() {
        String fileName = Tab2TextFieldFileName.getText().trim();
        if (fileName.isEmpty()) {
            statusLabel.setText("Status: Select or enter a file name.");
            return;
        }

        List<String> selectedSorts = new ArrayList<>();
        if (Tab2CheckBoxInsertion.isSelected())
            selectedSorts.add("Insertion Sort");
        if (Tab2CheckBoxSelection.isSelected())
            selectedSorts.add("Selection Sort");
        if (Tab2CheckBoxBubble.isSelected())
            selectedSorts.add("Bubble Sort");
        if (Tab2CheckBoxOptimizedBubble.isSelected())
            selectedSorts.add("Optimized Bubble Sort");
        if (Tab2CheckBoxMerge.isSelected())
            selectedSorts.add("Merge Sort");
        if (Tab2CheckBoxQuick.isSelected())
            selectedSorts.add("Quick Sort");
        if (Tab2CheckBoxHeap.isSelected())
            selectedSorts.add("Heap Sort");

        if (selectedSorts.isEmpty()) {
            statusLabel.setText("Status: Check at least one algorithm.");
            return;
        }

        try {
            int[] data = FileManager.loadArray(USER_FILES_DIR + "/" + fileName);
            StringBuilder output = new StringBuilder();
            output.append("Results for ").append(fileName).append(" (n = ").append(data.length).append(")\n");
            output.append("------------------------------------------------------------\n");

            for (String algo : selectedSorts) {
                DataResults res = runner.runSort(algo, data, "USER_FILE", null);
                output.append(String.format("%-22s | Comparisons: %-10d | Time: %.4f ms\n",
                        res.getAlgorithmName(), res.getComparisons(), res.getmilliSec()));
            }

            Tab2TextAreaFileViewer.setText(output.toString());
            progressBar.setProgress(1.0);
            statusLabel.setText("Status: Tests complete.");
        } catch (IOException e) {
            statusLabel.setText("Status: Could not load file - " + e.getMessage());
            e.printStackTrace();
        }

        
        //TODO: add output to CSV FILE
    }

    // updating the toggle button to show what graph it is displaying
    @FXML
    void TabGraphsToggleAction() {
        if (TabGraphsToggle.isSelected()) {
            TabGraphsToggle.setText("Showing: Time (ms)");
        } else {
            TabGraphsToggle.setText("Showing: Basic Operation");
        }
        plotGraph(); // will update the graph upon user clicking it to show what they like
    }

    // plotting the best, avg, & worse case scenario of the selected algo
    @FXML
    private void plotGraph() {
        String csvFile = Tab5ListViewCSVFiles.getSelectionModel().getSelectedItem();
        String selectedAlgo = ComboBoxAlgo.getValue();
        // error checking to make sure the csv and selected algorithm exists
        if (csvFile == null || selectedAlgo == null) {
            return;
        }

        // Step 1: Prepare the foundations of the graph based on user selection
        boolean showTime = TabGraphsToggle.isSelected(); // determine whether to show a y-axis time or basic operation
        TabGraphLineChart.getData().clear(); // wipe out previous graph to prepare new one
        TabGraphLineChart.setTitle(selectedAlgo); // show the graph name based on the user's selection
        if (showTime) {
            TabGraphLineChart.getYAxis().setLabel("Time (ms)");
        } else {
            TabGraphLineChart.getYAxis().setLabel("Basic Operations");
        }

        // prepping the best, avg, and worse
        XYChart.Series<Number, Number> asc = new XYChart.Series<>();
        asc.setName("Ascending order");
        XYChart.Series<Number, Number> rand = new XYChart.Series<>();
        rand.setName("Random order");
        XYChart.Series<Number, Number> desc = new XYChart.Series<>();
        desc.setName("Descending order");

        // Step 2: Read the CSV file results
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILES_DIR + "/" + csvFile))) {
            br.readLine(); // skip reading the CSV header

            String line;
            while ((line = br.readLine()) != null) {
                // 1. algo name, 2. case type, 3. input size, 4. basic op, 5. time, 6. found
                // index (not needed)
                String[] colResults = line.split(",");
                // checking that the CSV file being read is in the correct format through the
                // length of columns
                if (colResults.length < 5) {
                    continue;
                }

                String algoName = colResults[0];
                String caseType = colResults[1];
                // make sure the algorithm name is the same as what user selected
                if (!algoName.equalsIgnoreCase(selectedAlgo)) {
                    continue;
                }

                int inputSize = Integer.parseInt(colResults[2]);

                double y_axis;
                if (showTime) {
                    y_axis = Double.parseDouble(colResults[4]); // y-axis = time (ms)
                } else {
                    y_axis = Double.parseDouble(colResults[3]); // y-axis = basic operations
                }
                // Step 3: Create the data point based on read data from CSV
                XYChart.Data<Number, Number> dataPoint = new XYChart.Data<>(inputSize, y_axis);

                // Step 4: Identifying the case scenario
                if (caseType.equalsIgnoreCase("ASCENDING") || caseType.equalsIgnoreCase("BEST")) {
                    asc.getData().add(dataPoint);
                } else if (caseType.equalsIgnoreCase("RANDOM") || caseType.equalsIgnoreCase("AVERAGE")) {
                    rand.getData().add(dataPoint);
                } else if (caseType.equalsIgnoreCase("DESCENDING") || caseType.equalsIgnoreCase("WORST")) {
                    desc.getData().add(dataPoint);
                }
            }
            // Step 5: Display the graph to user
            // make sure the data is not empty to be able to display and not confuse user of still loading
            // checking if user selected checkbox then display the graph to user
            if (chkBoxAsc.isSelected() && !asc.getData().isEmpty()) { TabGraphLineChart.getData().add(asc); }
            if (chkBoxRand.isSelected() && !rand.getData().isEmpty()) { TabGraphLineChart.getData().add(rand); }
            if (chkBoxDesc.isSelected() && !desc.getData().isEmpty()) { TabGraphLineChart.getData().add(desc); }
        } catch (IOException exception) {
            statusLabel.setText("Status: Error reading CSV: " + exception.getMessage());
        }
    }

    // Desc: a helper function that refresh the list view of all files on the side to keep it updated
    // Input: N/A
    // Output: All list views in the GUI will be refreshed to be up-to-date
    private void refreshFileLists() {
        // Tab 1 list views
        loadFolder(USER_FILES_DIR, Tab1ListViewUserFiles);
        loadFolder(CSV_FILES_DIR, Tab1ListViewCSVFiles);

        // Tab 2 list views
        loadFolder(USER_FILES_DIR, Tab2ListViewUserFiles);
        loadFolder(CSV_FILES_DIR, Tab2ListViewCSVFiles);

        // Tab 3 list views
        loadFolder(CSV_FILES_DIR, Tab3ListViewCSVFiles);

        // Tab 4 list views
        loadFolder(USER_FILES_DIR, Tab4ListViewUserFiles);
        loadFolder(CSV_FILES_DIR, Tab4ListViewCSVFiles);
        loadFolder(SORTED_FILES_DIR, Tab4ListViewUserOutput);

        // Tab 5 list views
        loadFolder(CSV_FILES_DIR, Tab5ListViewCSVFiles);

        // Search tab list views
        loadFolder(SORTED_FILES_DIR, TabSearchListViewUserFiles);
        loadFolder(CSV_FILES_DIR, TabSearchListViewCSVFiles);
    }

    // Desc: a helper function that will copy what file the user clicks from the list view
    // afterwards, it will autofill a textbox that the user usually fills
    // Input: The list view we are listening for clicks, the text field that requires autofill
    // Output: File name is copied over to a text field
    private void copyFileName(ListView<String> listView, TextField txtbox) {
        // getting whatever user clicked from list view
        String selected = listView.getSelectionModel().getSelectedItem(); 
        if (selected != null) {
            // set the text to what user chose
            txtbox.setText(selected);
        }
    }

    // Desc: A function to load what ever files into the list view object based on what's inside the specified folder
    // Input: Folder path to be analyzed, the list view to be modified
    // Output: A list of files displayed to the list view object
    private void loadFolder(String folderPath, ListView<String> listViews) {
        // Step 1: Check list view exists before we modify
        if (listViews == null) { return; } // making sure the list view exists
        // Step 2: Clear out any old files presented in the list view to update it with the newest files
        listViews.getItems().clear(); 

        // Step 3: Make the folder path if it does not exist
        File folder = new File(folderPath);
        folder.mkdirs();

        // Step 4: Read the files within that folder
        File[] files = folder.listFiles(); 

        // Step 5: Update the list view to show all the files
        if (files != null) {
            for (File file : files) { // for every file in that folder, we will add to that list view
                if (file.isFile()) {
                    listViews.getItems().add(file.getName());
                }
            }
        }
    }
}
