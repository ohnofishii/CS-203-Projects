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
    private final String AUTO_FILES_DIR = "data/inputs";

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
    void TabGraphsToggleAction(ActionEvent event) {
        //TODO: Graphs Tab toggle button
    }

    // Tab 3: auto test
    @FXML
    private void autoTestCreateFileButton() {
        try {
            statusLabel.setText("Status: Running automated suite...");
            int[] sizes = { 100, 1000, 5000, 10000 };
            List<DataResults> results = runner.runAutoSuite(sizes, AUTO_FILES_DIR, "data/results.csv");

            StringBuilder output = new StringBuilder();
            output.append("Automated Suite Complete! Saved to data/results.csv\n");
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

    @FXML
    void createCSVButton(ActionEvent event) {
        //TODO: Generate and save the CSV here.
    }

        // creating a test file
    @FXML
    private void createFileButton() {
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
            int[] data = DataGenerator.generateRandom(count);
            FileManager.saveArray(data, fullPath);

            log.append("Created: ").append(fullPath)
                    .append(" (").append(count).append(" numbers)\n");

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
    void createFileButtonSearch(ActionEvent event) {
        //TODO: Load the selected file, run the chosen searches, and show/save results.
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
    }

    @FXML
    public void initialize() {
        // Set up Tab 1 Spinners (min, max, initialValue, step)
        // TODO: Determine a better value to put on these spinners
        Tab1SpinnerMaxVal.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(10, 100_000_000, 10000, 100));
        Tab1SpinnerNumOfNum.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000_000, 1000, 100));

        // Set up Tab 3 Spinners
        Tab3SpinnerMin.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 99_999_999, 10, 100));
        Tab3SpinnerMax.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000_000, 1000, 100));
        Tab3SpinnerNumOfTests.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 1_000_000, 100, 100));
        Tab3SpinnerMaxVal.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(10, 10_000_000, 1000, 100));

        // Listen for user clicking on buttons
        Tab1ButtonAction.setOnAction(event -> createFileButton());
        Tab2ButtonAction.setOnAction(event -> createTestFile());
        Tab3ButtonAction.setOnAction(event -> autoTestCreateFileButton());

        // Clicking a file in Tab 2 fills the filename box automatically
        Tab2ListViewUserFiles.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                Tab2TextFieldFileName.setText(newVal);
            }
        });

        refreshFileLists();
        statusLabel.setText("Status: Ready");
    }

    // Helper: refreshing the file list on the side to keep it updated
    private void refreshFileLists() {
        loadFolderIntoLists(USER_FILES_DIR, Tab1ListViewUserFiles, Tab2ListViewUserFiles);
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
