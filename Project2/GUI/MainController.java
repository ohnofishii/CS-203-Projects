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

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.Tab;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainController {

    private DataRunner runner = new DataRunner();
    private final String USER_FILES_DIR = "data/user_files";
    private final String AUTO_FILES_DIR = "data/inputs";

    @FXML
    private Tab Graphs;

    // Tab 1: Create a Test File
    @FXML
    private Button Tab1ButtonAction;
    @FXML
    private ListView<String> Tab1ListViewAutoFiles;
    @FXML
    private ListView<String> Tab1ListViewUserFiles;
    @FXML
    private Spinner<Integer> Tab1SpinnerMaxVal;
    @FXML
    private Spinner<Integer> Tab1SpinnerNumOfFiles;
    @FXML
    private Spinner<Integer> Tab1SpinnerNumOfNum;
    @FXML
    private TextArea Tab1TextAreaFileViewer;
    @FXML
    private TextField Tab1TextFieldFileName;

    // Tab 2: Use a Test File
    @FXML
    private Button Tab2ButtonAction;
    @FXML
    private CheckBox Tab2CheckBoxBubble;
    @FXML
    private CheckBox Tab2CheckBoxGnome;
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
    private ListView<String> Tab2ListViewAutoFiles;
    @FXML
    private ListView<String> Tab2ListViewUserFiles;
    @FXML
    private TextArea Tab2TextAreaFileViewer;
    @FXML
    private TextField Tab2TextFieldFileName;

    // Tab 3: Automated Tests
    @FXML
    private Button Tab3ButtonAction;
    @FXML
    private CheckBox Tab3CheckBoxBubble;
    @FXML
    private CheckBox Tab3CheckBoxCreateNew;
    @FXML
    private CheckBox Tab3CheckBoxGnome;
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
    private ListView<String> Tab3ListViewAutoFiles;
    @FXML
    private ListView<String> Tab3ListViewUserFiles;
    @FXML
    private Spinner<Integer> Tab3SpinnerMaxVal;
    @FXML
    private Spinner<Integer> Tab3SpinnerNumOfFiles;
    @FXML
    private Spinner<Integer> Tab3SpinnerNumOfNum;
    @FXML
    private TextArea Tab3TextAreaFileViewer;
    @FXML
    private TextField Tab3TextFieldFileName;

    // Status Bar & Other Lists
    @FXML
    private ProgressBar progressBar;
    @FXML
    private Label statusLabel;
    @FXML
    private ListView<String> userFiles11;
    @FXML
    private ListView<String> userFiles113;

    @FXML
    public void initialize() {
        // Set up Tab 1 Spinners (min, max, initialValue, step)
        // TODO: Determine a better value to put on these spinners
        Tab1SpinnerNumOfNum.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(100_000, 100_000_000, 1000, 100));
        Tab1SpinnerMaxVal.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(10, 100_000_000, 10000, 100));
        Tab1SpinnerNumOfFiles.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 50, 1, 1));

        // Set up Tab 3 Spinners
        Tab3SpinnerNumOfNum.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 1_000_000, 1000, 100));
        Tab3SpinnerMaxVal.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(10, 10_000_000, 10000, 100));
        Tab3SpinnerNumOfFiles.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 50, 1, 1));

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

    // creating a test file
    @FXML
    private void createFileButton() {
        int count = Tab1SpinnerNumOfNum.getValue();
        int numFiles = Tab1SpinnerNumOfFiles.getValue();
        String baseName = Tab1TextFieldFileName.getText().trim();

        if (baseName.isEmpty()) {
            statusLabel.setText("Status: Enter a file name first.");
            return;
        }

        try {
            StringBuilder log = new StringBuilder();
            for (int i = 1; i <= numFiles; i++) {
                String fileName;
                if (numFiles == 1) {
                    fileName = baseName + ".txt";
                } else {
                    fileName = baseName + "_" + i + ".txt";
                }

                String fullPath = USER_FILES_DIR + "/" + fileName;
                int[] data = DataGenerator.generateRandom(count);
                FileManager.saveArray(data, fullPath);

                log.append("Created: ").append(fullPath)
                        .append(" (").append(count).append(" numbers)\n");
            }

            Tab1TextAreaFileViewer.setText(log.toString());
            refreshFileLists();
            progressBar.setProgress(1.0);
            statusLabel.setText("Status: File(s) created.");
        } catch (IOException e) {
            statusLabel.setText("Status: Error saving file - " + e.getMessage());
            e.printStackTrace();
        }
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

    // Helper: refreshing the file list on the side to keep it updated
    private void refreshFileLists() {
        loadFolderIntoLists(USER_FILES_DIR, Tab1ListViewUserFiles, Tab2ListViewUserFiles, Tab3ListViewUserFiles);
        loadFolderIntoLists(AUTO_FILES_DIR, Tab1ListViewAutoFiles, Tab2ListViewAutoFiles, Tab3ListViewAutoFiles);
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