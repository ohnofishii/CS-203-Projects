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
import javafx.stage.FileChooser;
import javafx.stage.Window;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ToggleButton;
import javafx.scene.Node;
import javafx.scene.control.Alert;

// javaFX plotting out a graph
import javafx.scene.chart.XYChart;

// basic required java functions
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class MainController {

    private DataRunner runner = new DataRunner();
    // directories to call upon
    private final String USER_FILES_DIR = "data/user_files";
    private final String CSV_FILES_DIR = "data/CSV_files";
    private final String SORTED_FILES_DIR = "data/sorted_files";
    //private final String INPUT_FILES_DIR = "data/inputs";

    
    // array list of all algorithms 
    private final List<String> SORT = List.of("Selection Sort", "Bubble Sort", "Optimized Bubble Sort",
            "Insertion Sort", "Merge Sort", "Quick Sort", "Heap Sort");
    private final List<String> SEARCH = List.of("Sequential Search (Iterative)", "Sequential Search (Recursive)",
            "Binary Search (Iterative)", "Binary Search (Recursive)");

    //create a array for checkboxes, initialized in the initializer
    private CheckBox[] tab2CheckBoxesSort;
    private CheckBox[] tab2CheckBoxesScenarios;
    private CheckBox[] tabSearchCheckBoxesSearch;
    private CheckBox[] tabSearchCheckBoxesScenarios;
    private CheckBox[] tab3CheckBoxesSort;
    private CheckBox[] tab3CheckBoxesSortScenarios;
    private CheckBox[] tab3CheckBoxesSearch;
    private CheckBox[] tab3CheckBoxesSearchScenarios;

    // variable used for tab4-files tab for delete button
    private Path selectedFileDir = null;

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
    private CheckBox tab2SelAll;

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
    private CheckBox tab2CheckBoxRandom;

    @FXML
    private CheckBox tab2CheckBoxAcending;

    @FXML
    private CheckBox tab2CheckBoxDecending;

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
    private CheckBox tab3SortSelAll;

    @FXML 
    private CheckBox tab3SearchSelAll;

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
    private CheckBox tab3CheckBoxRandom;

    @FXML
    private CheckBox tab3CheckBoxAcending;

    @FXML
    private CheckBox tab3CheckBoxDecending;

    @FXML
    private CheckBox Tab3CheckBoxSequential;

    @FXML
    private CheckBox Tab3CheckBoxSequentialRec;

    @FXML
    private CheckBox Tab3CheckBoxBinary;

    @FXML
    private CheckBox Tab3CheckBoxBinaryRec;

    @FXML
    private CheckBox tab3CheckBoxAverage;

    @FXML
    private CheckBox tab3CheckBoxWorst;

    @FXML
    private CheckBox tab3CheckBoxBest;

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
    private TextArea tab4TextArea;

    @FXML
    private ListView<String> Tab5ListViewCSVFiles;

    @FXML
    private LineChart<Number, Number> TabGraphLineChart;

    @FXML
    private ToggleButton TabGraphsToggle;

    @FXML
    private Button TabSearchButtonAction;

    @FXML 
    private CheckBox tabSearchSelAll;

    @FXML
    private CheckBox TabSearchCheckBoxBinary;

    @FXML
    private CheckBox TabSearchCheckBoxBinaryRec;

    @FXML
    private CheckBox TabSearchCheckBoxSequential;

    @FXML
    private CheckBox TabSearchCheckBoxSequentialRec;

    @FXML
    private CheckBox tabSearchCheckBoxAverage;

    @FXML
    private CheckBox tabSearchCheckBoxWorst;

    @FXML
    private CheckBox tabSearchCheckBoxBest;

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

    @FXML
    private CheckBox chkBoxOverlay;

    @FXML
    private Button tabSearchInput;

    @FXML
    private Button tabSortInput;


    // on action functions to use for updating the list view to autofill text box
    @FXML
    private void tab2UserFileClick() {
        copyFileName(Tab2ListViewUserFiles, Tab2TextFieldFileName);
    }

    @FXML
    private void tab2CsvClick() {
        copyFileName(Tab2ListViewCSVFiles, Tab2TextFieldFileNameCSV);
    }

    @FXML
    private void searchTabUserFileClick() {
        copyFileName(TabSearchListViewUserFiles, TabSearchTextFieldFileName);
    }

    @FXML
    private void searchTabCsvClick() {
        copyFileName(TabSearchListViewCSVFiles, TabSearchTextFieldFileNameCSV);
    }

    @FXML
    private void tab3CsvClick() {
        copyFileName(Tab3ListViewCSVFiles, Tab3TextFieldFileNameCSV);
    }

    // updating text area on tab 4 when a user clicks a file
    @FXML
    private void Tab4ListViewUserFilesClick() {
        copyFileContents(Tab4ListViewUserFiles, tab4TextArea, USER_FILES_DIR);
    }

    @FXML
    private void Tab4ListViewCSVFilesClick() {
        copyFileContents(Tab4ListViewCSVFiles, tab4TextArea, CSV_FILES_DIR);
    }

    @FXML
    private void Tab4ListViewUserOutputClick() {
        copyFileContents(Tab4ListViewUserOutput, tab4TextArea, SORTED_FILES_DIR);
    }

    @FXML
    private void importUserInput(ActionEvent event) {
        importInputFile(event, USER_FILES_DIR);
    }

    // Search Tab Import Button -> saves ONLY to data/sorted_files
    @FXML
    private void importSortedFile(ActionEvent event) {
        importInputFile(event, SORTED_FILES_DIR);
    }

    // Desc: in file tab, deletes a selected file
    @FXML
    private void Tab4DeleteFileAction() {
        // delete file --
        // set status label, method returns true/false
        if (FileManager.deleteFile(selectedFileDir))
            statusLabel.setText("File deleted: " + selectedFileDir);
        else
            statusLabel.setText("File not detected / nothing deleted");

        // refresh lists
        refreshFileLists();
    }
    
    @FXML
    private void tab2SelAllAction(){
        if(tab2SelAll.isSelected())
            for(CheckBox checkBox : tab2CheckBoxesSort)
            {
                checkBox.setSelected(true);
            }
        else
        {
            for(CheckBox checkBox : tab2CheckBoxesSort)
            {
                checkBox.setSelected(false);
            }
        }
    };

    @FXML
    private void tabSearchSelAllAction()
    {
        if(tabSearchSelAll.isSelected())
            for(CheckBox checkBox : tabSearchCheckBoxesSearch)
            {
                checkBox.setSelected(true);
            }
        else
        {
            for(CheckBox checkBox : tabSearchCheckBoxesSearch)
            {
                checkBox.setSelected(false);
            }
        }
    };

    @FXML
    private void tab3SortSelAllAction()
    {
        if(tab3SortSelAll.isSelected())
            for(CheckBox checkBox : tab3CheckBoxesSort)
            {
                checkBox.setSelected(true);
            }
        else
        {
            for(CheckBox checkBox : tab3CheckBoxesSort)
            {
                checkBox.setSelected(false);
            }
        }
    };
    
    @FXML
    private void tab3SearchSelAllAction()
    {
        if(tab3SearchSelAll.isSelected())
            for(CheckBox checkBox : tab3CheckBoxesSearch)
            {
                checkBox.setSelected(true);
            }
        else
        {
            for(CheckBox checkBox : tab3CheckBoxesSearch)
            {
                checkBox.setSelected(false);
            }
        }
    };

    // function to initialize anything that is required when booting up the GUI 
    @FXML
    public void initialize() {
        // Set up Tab 1 Spinners (min, max, initialValue, step)
        Tab1SpinnerMaxVal.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000_000, 10_000, 100));
        Tab1SpinnerNumOfNum.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(2, 100_000_000, 1_000, 100));

        // Set up Tab search Spinners
        TabSearchSpinnerTarget.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100_000_000, 1, 1));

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
        Tab2ButtonAction.setOnAction(event -> testUserFile());
        TabSearchButtonAction.setOnAction(event -> testFileButtonSearch());
        Tab3ButtonAction.setOnAction(event -> autoTestCreateFileButton());
        TabGraphsToggle.setOnAction(event -> TabGraphsToggleAction());
        ComboBoxAlgo.setOnAction(event -> plotGraph());

        // Graph stuff
        // Populate the algorithm dropdown 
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
                "Binary Search (Recursive)",
                "All Sorting Algorithms",
                "All Searching Algorithms");
        ComboBoxAlgo.getSelectionModel().selectFirst(); // choosing the 1st algo by default

        // start with all 3 cases checked so the graph shows immediately
        chkBoxAsc.setSelected(true);
        chkBoxRand.setSelected(true);
        chkBoxDesc.setSelected(true);

        // Prevent lag when toggling between Time and Basic Operations
        TabGraphLineChart.setAnimated(false);

        //create lists for checkboxes
        tab2CheckBoxesSort = new CheckBox[]
        {
            Tab2CheckBoxInsertion,
            Tab2CheckBoxSelection,
            Tab2CheckBoxBubble,
            Tab2CheckBoxOptimizedBubble,
            Tab2CheckBoxMerge,
            Tab2CheckBoxQuick,
            Tab2CheckBoxHeap
        };
        

        tab2CheckBoxesScenarios = new CheckBox[]
        {
            tab2CheckBoxRandom,
            tab2CheckBoxAcending,
            tab2CheckBoxDecending
        };
                
        tabSearchCheckBoxesSearch = new CheckBox[]
        { 
            TabSearchCheckBoxSequential,
            TabSearchCheckBoxSequentialRec,
            TabSearchCheckBoxBinary,
            TabSearchCheckBoxBinaryRec
        };

        tabSearchCheckBoxesScenarios  = new CheckBox[]
        {
            tabSearchCheckBoxAverage,
            tabSearchCheckBoxWorst,
            tabSearchCheckBoxBest
        };

        tab3CheckBoxesSort = new CheckBox[]
        {
            Tab3CheckBoxInsertion,
            Tab3CheckBoxSelection,
            Tab3CheckBoxBubble,
            Tab3CheckBoxOptimizedBubble,
            Tab3CheckBoxMerge,
            Tab3CheckBoxQuick,
            Tab3CheckBoxHeap,
        };

        tab3CheckBoxesSortScenarios = new CheckBox[]
        {
            tab3CheckBoxRandom,
            tab3CheckBoxAcending,
            tab3CheckBoxDecending
        };

        tab3CheckBoxesSearch = new CheckBox[]
        {
            Tab3CheckBoxSequential,
            Tab3CheckBoxSequentialRec,
            Tab3CheckBoxBinary,
            Tab3CheckBoxBinaryRec
        };

        tab3CheckBoxesSearchScenarios = new CheckBox[]
        {
            tab3CheckBoxAverage,
            tab3CheckBoxWorst,
            tab3CheckBoxBest
        };

        refreshFileLists(); // update the list view to show current files when booting up the GUI

        statusLabel.setText("Status: Ready"); // indicate that GUI is ready to be used
    }

    // Tab 2: using a test file
    // Desc: uses a test file, outputs data to a csv, and exports the sorted file to the sorted file folder
    @FXML
    private void testUserFile() {
        //get names of files
        String fileName = Tab2TextFieldFileName.getText().trim();
        String csvName = Tab2TextFieldFileNameCSV.getText().trim();

        //Check if text names are empty
        if (fileName.isEmpty()) {
            statusLabel.setText("Status: Select or enter a file name.");
            return; }
        if (csvName.isEmpty()) {
            statusLabel.setText("Status: Select or enter a CSV file name.");
            return; }
        
        //Get the selected sorting algorithms from checkboxes
        List<String> selectedSorts = new ArrayList<>();
        for( CheckBox checkBox: tab2CheckBoxesSort )
        {
            if ( checkBox.isSelected() )
                selectedSorts.add(checkBox.getText());
        }
        
        //Get the selected Scenarios
        List<String> selectedScenarios = new ArrayList<>();
        for( CheckBox checkBox: tab2CheckBoxesScenarios)
        {
            if ( checkBox.isSelected() )
                selectedScenarios.add(checkBox.getText().toUpperCase());
        }
        
        //Check if none is selected
        if (selectedSorts.isEmpty()) return;
        if(selectedScenarios.isEmpty()) return;

        //Collect the data using input and output, using both the file and csv
        try {
            // load the data from file into an array
            int[] data = FileManager.loadArray(USER_FILES_DIR + "/" + fileName);
            
            List<DataResults> results = new ArrayList<>();  
            List<String> outputFileNames = new ArrayList<>();
            //run each algorithm with the data and add the result to a list
            for (String algo : selectedSorts) {
                //set the output Directory
                String outputDir =
                        fileName.substring(0, fileName.length() - 4) +
                        "_"+ algo + ".txt";

                //add run sort to the result to list
                for(String scenarios : selectedScenarios){
                    String s = scenarios.toUpperCase();
                    results.add( runner.runSort(algo, data, s, SORTED_FILES_DIR + "/" +  outputDir ) );
                }

                //save the names of output dir for user to see in text area
                outputFileNames.add( outputDir );
            }

            //append the data to a csvFile
            FileManager.saveCsv(results, CSV_FILES_DIR + "/" + csvName);

            //create output for text area for user
            StringBuilder output = new StringBuilder();
            output.append("Results for ").append(fileName).append(" (n = ").append(data.length).append(")\n");
            output.append("Outputed to:\n");
            for(String name :outputFileNames){
                output.append(name + "\n");
            }

            output.append("------------------------------------------------------------\n");

            //add data to output to text area for user
            for (DataResults res : results) {
                output.append(res.toCsvRow()).append("\n");
            }

            //set the text for text area to output
            Tab2TextAreaFileViewer.setText(output.toString());

            refreshFileLists();

            progressBar.setProgress(1.0);
            statusLabel.setText("Status: Tests complete.");

        } catch (IOException e) {
            statusLabel.setText("Status: Could not load file - " + e.getMessage());
            e.printStackTrace();
        }

        
    }

    //tab search
    //Desc, Run a search test on a sorted file
    @FXML
    void testFileButtonSearch() {
        //get file name from user input
        String fileName = TabSearchTextFieldFileName.getText().trim();
        String csvName = TabSearchTextFieldFileNameCSV.getText().trim();

        //Check if names are empty
        if (fileName.isEmpty()) {
            statusLabel.setText("Status: Select or enter a file name.");
            return; }
        if (csvName.isEmpty()) {
            statusLabel.setText("Status: Select or enter a CSV file name.");
            return; }



        //get selected searching algorithms
        List<String> selectedSearch = new ArrayList<>();
            for( CheckBox checkBox: tabSearchCheckBoxesSearch )
            {
                if ( checkBox.isSelected() )
                    selectedSearch.add(checkBox.getText());
            }

        //Get the selected Scenarios
        List<String> selectedScenarios = new ArrayList<>();
        for( CheckBox checkBox: tabSearchCheckBoxesScenarios)
        {
            if ( checkBox.isSelected() )
                //substring to remove ..case from end of scenario name
                selectedScenarios.add(checkBox.getText().substring(0, checkBox.getText().length() - 5).toUpperCase());
        }

        //Check if none is selected
        if (selectedSearch.isEmpty()) {
            statusLabel.setText("Status: Check at least one algorithm.");
            return;
        }
        if (selectedScenarios.isEmpty()){
            statusLabel.setText("Status: Check at least one Scenarios.");
            return;
        }


        try {
            // load the data from file into an array
            int[] data = FileManager.loadArray(SORTED_FILES_DIR + "/" + fileName);

            //create output for text area for user
            StringBuilder output = new StringBuilder();
            output.append("Results for ").append(fileName).append(" (n = ").append(data.length).append(")\n");
            output.append("------------------------------------------------------------\n");

            //run each algorithm with the data and add the results to a a list
            List<DataResults> results = new ArrayList<>();
            for (String algo : selectedSearch) {
                for(String scenario : selectedScenarios ){
                    results.add( runner.runSearch(algo, data, TabSearchSpinnerTarget.getValue(), scenario) );
                } 
            }

            //append the data to a csvFile
            FileManager.saveCsv(results, CSV_FILES_DIR + "/" + csvName);

            //add data to output to text area for user
            for (DataResults res : results) {
                output.append(res.toCsvRow()).append("\n");
            }

            //set the text for text area to output
            TabSearchTextAreaFileViewer.setText(output.toString());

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
            // get name of file from user
            String fileName = Tab3TextFieldFileNameCSV.getText().trim();
            if (fileName.isEmpty()) {
                statusLabel.setText("Status: Enter a file name first.");
                return;
            }

            progressBar.setProgress(0.1);

            //get checked sorting algorithms from user
            List<String> selectedSorts = new ArrayList<>();
                for( CheckBox checkBox: tab3CheckBoxesSort )
                {
                    if ( checkBox.isSelected() )
                        selectedSorts.add(checkBox.getText());
                }
            List<String> selectedSortScenarios = new ArrayList<>();
            for( CheckBox checkBox: tab3CheckBoxesSortScenarios)
            {
                if ( checkBox.isSelected() )
                    selectedSortScenarios.add(checkBox.getText().toUpperCase());
            }
            List<String> selectedSearch = new ArrayList<>();
            for( CheckBox checkBox: tab3CheckBoxesSearch)
            {
                if ( checkBox.isSelected() )
                    selectedSearch.add(checkBox.getText());
            }
            List<String> selectedSearchScenarios = new ArrayList<>();
            for( CheckBox checkBox: tab3CheckBoxesSearchScenarios)
            {
                if ( checkBox.isSelected() )
                    //substring to remove ..case from end of scenario name
                    selectedSearchScenarios.add(checkBox.getText().substring(0, checkBox.getText().length() - 5).toUpperCase());
            }


            progressBar.setProgress(0.15);
            statusLabel.setText("Status: Running automated suite...");

            // collect and store the sizes for each test case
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
            progressBar.setProgress(0.2);

            //get the results when running the algorithms
            //# runAutoSuite appends results to csvFile, also creates input files.
            List<DataResults> results = runner.runAutoSuite(sizes, "data/inputs/", CSV_FILES_DIR + "/" + fileName, selectedSorts, selectedSortScenarios, selectedSearch, selectedSearchScenarios );
            progressBar.setProgress(0.9);

            //create output for text area for user
            StringBuilder output = new StringBuilder();
            output.append("Automated Suite Complete! Saved to ").append(CSV_FILES_DIR + "/" + fileName).append("\n");
            output.append("Total tests run: ").append(results.size()).append("\n\n");
            output.append(DataResults.getCsvHeader()).append("\n");

            //add data to output for text area for user
            for (DataResults res : results) {
                output.append(res.toCsvRow()).append("\n");
            }

            //set the text area to the output
            Tab3TextAreaFileViewer.setText(output.toString());

            refreshFileLists();

            statusLabel.setText("Status: Auto suite complete.");
            progressBar.setProgress(1);
        } catch (IOException e) {
            statusLabel.setText("Status: Error running auto suite - " + e.getMessage());
            e.printStackTrace();
        }
    }

    // creates the CSV file based on if sorting or searching is applied
    @FXML
    void createCSVButton(ActionEvent event) {
        // use radio button to get selected type
        RadioButton selectedRadio = (RadioButton) SortOrSearch.getSelectedToggle();
        String buttonText = selectedRadio.getText();

        // get baseName from textField
        String baseName = Tab1TextFieldFileNameCSV.getText().trim();
        if (baseName.isEmpty()) {
            statusLabel.setText("Status: Enter a file name first.");
            return;
        }

        try {
            StringBuilder log = new StringBuilder();

            // append sorting or searching based on selection
            String fileName;
            if (buttonText.equals("Sorting"))
                fileName = baseName + "_Sorting" + ".csv";
            else
                fileName = baseName + "_Searching" + ".csv";

            String fullPath = CSV_FILES_DIR + "/" + fileName;
            // create the file with header
            FileManager.createEmptyCSV(fullPath);

            log.append("Created: ").append(fullPath);

            // send output for user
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
        // get size of array based on spinner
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

            // generate data and save to file
            int[] data = DataGenerator.generateRandom(count);
            FileManager.saveArray(data, fullPath);

            log.append("Created: ").append(fullPath)
                    .append(" (").append(count).append(" numbers)\n");

            // send output for user
            Tab1TextAreaFileViewer.setText(log.toString());
            refreshFileLists();
            progressBar.setProgress(1.0);
            statusLabel.setText("Status: File(s) created.");
        } catch (IOException e) {
            statusLabel.setText("Status: Error saving file - " + e.getMessage());
            e.printStackTrace();
        }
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
    void plotGraph() {
        String csvFile = Tab5ListViewCSVFiles.getSelectionModel().getSelectedItem();
        String selectedAlgo = ComboBoxAlgo.getValue();
        // error checking to make sure the csv and selected algorithm exists
        if (csvFile == null || selectedAlgo == null) {
            return;
        }

        // Change the check box names to better reflect what best fits the scenario.
        // If the user selects a search algo, show the searching text 
        if (selectedAlgo.toLowerCase().contains("search")) {
            chkBoxAsc.setText("Show Best Case");
            chkBoxRand.setText("Show Average Case");
            chkBoxDesc.setText("Show Worst Case");
        } else { // go back to the sorting text
            chkBoxAsc.setText("Show Ascending Order");
            chkBoxRand.setText("Show Random Order");
            chkBoxDesc.setText("Show Descending Order");
        }

        List<String> cases = new ArrayList<>();

        if (chkBoxAsc.isSelected()) {
            cases.add("ASCENDING");
            cases.add("BEST");
        }
        if (chkBoxRand.isSelected()) {
            cases.add("RANDOM");
            cases.add("AVERAGE");
        }
        if (chkBoxDesc.isSelected()) {
            cases.add("DESCENDING");
            cases.add("WORST");
        }
        if (cases.isEmpty()) {
            TabGraphLineChart.getData().clear();
            return;
        }

        // Determining if user wants to show all sorting, all searching, or their
        // personal selection.
        List<String> algos;
        if (selectedAlgo.equalsIgnoreCase("All Sorting Algorithms")) {
            algos = SORT;
        } else if (selectedAlgo.equalsIgnoreCase("All Searching Algorithms")) {
            algos = SEARCH;
        } else {
            algos = List.of(selectedAlgo);
        }

        boolean showTime = TabGraphsToggle.isSelected(); // determining if user had clicked to show time
        String yAxis;
        if (showTime) {
            yAxis = "Time (ms)";
        } else {
            yAxis = "Basic Operations";
        }

        boolean clearChart = !chkBoxOverlay.isSelected() || !yAxis.equals(TabGraphLineChart.getYAxis().getLabel());

        if (clearChart) {
            TabGraphLineChart.setTitle(selectedAlgo);
        } else {
            TabGraphLineChart.setTitle("Algorithm Comparison");
        }

        try {
            plotCsvToGraph(TabGraphLineChart, new File(CSV_FILES_DIR, csvFile), algos, cases, showTime, clearChart);
        } catch (IOException e) {
            statusLabel.setText("Status: Error reading CSV: " + e.getMessage());
        }
    }

    // Desc: Open File Explorer so user can put their own .txt input. This will validate their input to determine if it is good to use.
    // This will copy their inputted file to avoid overwriting existing files.
    // Input: A user clicking the import button in the GUI
    // Output: Copes the valid .txt file into the user files
    private void importInputFile(ActionEvent event, String folderPath) {
        FileChooser fc = new FileChooser();
        fc.setTitle("Import Input File (.txt)");
        // filter the user's selection to only show .txt files
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files (*.txt)", "*.txt"));

        // Step 1: Opening File Explorer
        Window window = ((Node) event.getSource()).getScene().getWindow();
        File selectedFile = fc.showOpenDialog(window);

        // User did not select file; stop
        if (selectedFile == null) { return; }

        // Step 2: Validate the provided file 
        if (!FileManager.validImportedFile(selectedFile)) {
            showError("Invalid File", "File must be a non-empty .txt file with one integer per line."); // telling user why it did not accept
            statusLabel.setText("Status: Import rejected.");
            return; // stopping before copying anything
        }

        // Step 3: copy the given file into user files
        try {
            Path targetDir = Path.of(folderPath);
            Files.createDirectories(targetDir); // create the targetted directory if it does not exist yet
            Path dest = targetDir.resolve(selectedFile.getName()); // combine folder path with given file

            // checking if there is a duplicate file name in the target directory
            if (Files.exists(dest)) {
                showError("File Already Exists", "\"" + selectedFile.getName() + "\" already exists"); // warn user about dupe files
                statusLabel.setText("Status: Import rejected due to file already existing.");
                return;
            }

            Files.copy(selectedFile.toPath(), dest);
            refreshFileLists(); // updating the list view
            statusLabel.setText("Status: Imported " + selectedFile.getName());
        } catch (IOException e) {
            showError("Import Failed", "Could not copy file: " + e.getMessage());
            statusLabel.setText("Status: Import failed.");
        }
    }

    // Desc: Displays a blocking popup error dialog to the user
    // Input: The window's title, the error message to explain to user
    // Output: A JavaFX alert window about the given parameters
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR); // creating a JavaFX error popup that will be red
        alert.setTitle(title); 
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait(); // display pop up and wait until user acknowledges it
    }

    // Desc: a helper function that refresh the list view of all files on the side
    // to keep it updated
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

    // Desc: a helper function that will copy what file the user clicks from the
    // list view
    // afterwards, it will autofill a textbox that the user usually fills
    // Input: The list view we are listening for clicks, the text field that
    // requires autofill
    // Output: File name is copied over to a text field
    private void copyFileName(ListView<String> listView, TextField txtbox) {
        // getting whatever user clicked from list view
        String selected = listView.getSelectionModel().getSelectedItem();
        statusLabel.setText("Selected: " + selected);
        if (selected != null) {
            // set the text to what user chose
            txtbox.setText(selected);
        }
    }

    // Desc: a helper function that will copy contents of a file that a user clicks
    // to a textArea
    // Input: The list view we are listening for clicks, the text area that requires
    // autofill
    // Output: File contents is copied over to a text area
    private void copyFileContents(ListView<String> listView, TextArea txtbox, String parentFolder) {
        // getting whatever user clicked from list view
        String selected = listView.getSelectionModel().getSelectedItem();
        statusLabel.setText("Selected: " + selected);
        if (selected != null) {
            // get the location of contents
            Path filePath = Path.of(parentFolder, selected);

            // update selected file for delete file button;
            selectedFileDir = filePath;

            String contents = "";
            try {
                contents = Files.readString(filePath);
            } catch (IOException e) {
                System.err.println("Failed to load file: " + e.getMessage());
            }

            // set the text to what user chose
            txtbox.setText(contents);
        }
    }

    // Desc: A function to load what ever files into the list view object based on
    // what's inside the specified folder
    // Input: Folder path to be analyzed, the list view to be modified
    // Output: A list of files displayed to the list view object
    private void loadFolder(String folderPath, ListView<String> listViews) {
        // Step 1: Check list view exists before we modify
        if (listViews == null) {
            return;
        } // making sure the list view exists
          // Step 2: Clear out any old files presented in the list view to update it with
          // the newest files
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

    private void plotCsvToGraph(LineChart<Number, Number> graph, File csvFile, List<String> algorithms,
            List<String> caseTypes, boolean showTime, boolean clearGraph) throws IOException {
        if (clearGraph) {
            graph.getData().clear();
        }

        if (showTime) {
            graph.getYAxis().setLabel("Time (ms)");
        } else {
            graph.getYAxis().setLabel("Basic Operations");
        }


        List<XYChart.Series<Number, Number>> legendList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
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

                // checking if there are algorithms that can be analyzed
                // if so, we check if the algorithm we want to analyze is in the CSV
                // if found, get out of the if block; otherwise, go to next line of CSV
                if (algorithms != null && !algorithms.isEmpty()) {
                    boolean equals = false;
                    for (String algo : algorithms) {
                        if (algo.equalsIgnoreCase(algoName)) {
                            equals = true;
                            break;
                        }
                    }
                    if (!equals) {
                        continue;
                    }
                }
                // checking if there are case types that can be analyzed
                // if so, we check if the case type we want to analyze is in the CSV
                // if found, get out of the if block; otherwise, go to next line of CSV
                if (caseTypes != null && !caseTypes.isEmpty()) {
                    boolean equals = false;
                    for (String c : caseTypes) {
                        if (c.equalsIgnoreCase(caseType)) {
                            equals = true;
                            continue;
                        }
                    }
                    if (!equals) {
                        continue;
                    }
                }

                int inputSize = Integer.parseInt(colResults[2]);

                double yAxis;
                if (showTime) {
                    yAxis = Double.parseDouble(colResults[4]);
                } else {
                    yAxis = Double.parseDouble(colResults[3]);
                }

                // Formatting the legend of every line's name to have the example:
                // MERGE SORT (RANDOM)
                String legendNames = algoName + " (" + caseType + ")";

                XYChart.Series<Number, Number> algoSeries = null;
                // checking if there is already an algorithm currently plotted
                // if so, store in the legendList and break out of loop; will save hassle of
                // recreating the line
                for (XYChart.Series<Number, Number> algo : legendList) {
                    if (algo.getName().equalsIgnoreCase(legendNames)) {
                        algoSeries = algo;
                        break;
                    }
                }

                // the algo was not found, so we gotta make new lines
                if (algoSeries == null) {
                    algoSeries = new XYChart.Series<>();
                    algoSeries.setName(legendNames); // setting the legend at bottom to algorithm names
                    legendList.add(algoSeries);
                }
                algoSeries.getData().add(new XYChart.Data<Number, Number>(inputSize, yAxis)); // plot the point
            }
        }
        // Only add lines that are NOT on the graph.
        // create a series of all the lines labled in the legend
        for (XYChart.Series<Number, Number> series : legendList) {
            boolean alreadyPlotted = false; // flag to determine whether it's plotted or not
            // create a series of all the existing lines on the graph
            for (XYChart.Series<Number, Number> existingLine : graph.getData()) {
                // comparing if the line's name that is on the graph is the same as the one in
                // the legend.
                if (existingLine.getName().equalsIgnoreCase(series.getName())) {
                    alreadyPlotted = true;
                    break;
                }
            }
            if (!alreadyPlotted) {
                graph.getData().add(series);
            } // update the lines and legend
        }
    }
}
