/*
* By Jake Escala & Alessandro Nguyen
* CS203
* Fall 26
* Project Activity #2
*/

package Project2.GUI;

import Project2.Backend.DataResults;
import Project2.Backend.DataRunner;
import Project2.Backend.DataGenerator;
import Project2.Backend.FileManager;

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
import javafx.scene.control.ToggleButton;

import java.io.File;
import java.io.IOException;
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
    private LineChart<?, ?> TabGraphLineChart;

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

    @FXML
    void TabGraphsToggleAction() {
        //TODO: Graphs Tab toggle button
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
                sizes = new int[numOfTests];

                int min = Tab3SpinnerMin.getValue();
                int max = Tab3SpinnerMax.getValue();
                int increment = (max - min) / (numOfTests - 1);
                for( int i = 0; i < sizes.length; i++) {
                    sizes[i] = min + ( increment * i );
                }
            }

            List<DataResults> results = runner.runAutoSuite(sizes, CSV_FILES_DIR, CSV_FILES_DIR +"/" + name);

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

    @FXML
    public void initialize() {
        // Set up Tab 1 Spinners (min, max, initialValue, step)
        // TODO: Determine a better value to put on these spinners
        Tab1SpinnerMaxVal.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000_000, 10000, 100));
        Tab1SpinnerNumOfNum.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(2, 100_000_000, 1000, 100));
        
        //Set up Tab search Spinners
        TabSearchSpinnerTarget.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000_000, 1, 1));

        // Set up Tab 3 Spinners
        Tab3SpinnerMin.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99_999_999, 10, 100));
        Tab3SpinnerMax.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000_000, 1000, 100));
        Tab3SpinnerNumOfTests.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000, 100, 100));
        Tab3SpinnerMaxVal.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(2, 100_000_000, 1000, 100));

        // Listen for user clicking on buttons
        Tab1ButtonAction.setOnAction(event -> createFileButton());
        Tab2ButtonAction.setOnAction(event -> createTestFile());
        TabSearchButtonAction.setOnAction(event -> createFileButtonSearch());
        Tab3ButtonAction.setOnAction(event -> autoTestCreateFileButton());
        TabGraphsToggle.setOnAction(event -> TabGraphsToggleAction());

        //Create all event listeners
        // Clicking a user file in Tab 2 fills the user filename box automatically
        Tab2ListViewUserFiles.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                Tab2TextFieldFileName.setText(newVal);
            }
        });
        // Clicking a csv file in Tab 2 fills the CSV filename box automatically
        Tab2ListViewCSVFiles.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                Tab2TextFieldFileNameCSV.setText(newVal);
            }
        });
        // Clicking a user file in Tab Search fills the user filename box automatically
        TabSearchListViewUserFiles.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                TabSearchTextFieldFileName.setText(newVal);
            }
        });
        // Clicking a csv file in Tab Search fills the CSV filename box automatically
        TabSearchListViewCSVFiles.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                TabSearchTextFieldFileNameCSV.setText(newVal);
            }
        });
        // Clicking a csv file in Tab 3 fills the CSV filename box automatically
        Tab3ListViewCSVFiles.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                Tab3TextFieldFileNameCSV.setText(newVal);
            }
        });
        // Clicking a csv file in Tab graphs applies the csv to the graph automatically
        Tab5ListViewCSVFiles.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                //TODO: add function change graph through csv file.
            }
        });

        refreshFileLists();
        statusLabel.setText("Status: Ready");
    }

    // Helper: refreshing the file list on the side to keep it updated
    private void refreshFileLists() {
        loadFolderIntoLists(USER_FILES_DIR, Tab1ListViewUserFiles, Tab2ListViewUserFiles, Tab4ListViewUserFiles);
        loadFolderIntoLists(SORTED_FILES_DIR, TabSearchListViewUserFiles, Tab4ListViewUserOutput);
        loadFolderIntoLists(CSV_FILES_DIR, Tab1ListViewCSVFiles, Tab2ListViewCSVFiles, TabSearchListViewCSVFiles, Tab3ListViewCSVFiles, Tab4ListViewCSVFiles, Tab5ListViewCSVFiles);
    }

    @SafeVarargs
    private final void loadFolderIntoLists(String folderPath, ListView<String>... listViews) {
        File folder = new File(folderPath);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        for (ListView<String> lv : listViews) {
            if (lv != null) {
                lv.getItems().clear();
            }
        }

        File[] files = folder.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isFile()) {
                    for (ListView<String> lv : listViews) {
                        if (lv != null) {
                            lv.getItems().add(f.getName());
                        }
                    }
                }
            }
        }
    }
    

}
