CS-203 Fall 26
Project #2
Jake Escala & Alessandro Nguyen

Project Title: Sorting & Searching Algorithm Analyzer

Description: A JavaFX application that allows users to generate datasets, perform the test of the specified sorting and searching algorithms, export results into a CSV, and visualizes the algorithm's performance between the basic operation performed and time it took to complete. We have provided an executable so there will be zero dependencies the user must install in order to run the JavaFX application. The program is only compatible on Window 10/11 devices.

HOW TO RUN:
Step 1. Extract the file: EscalaNguyen-CS203-F26-Project2.winzip.
Step 2. Open the 'executable' folder and make sure there is a 'data' folder and the executable in the same directory.
	If there is no 'data' folder 
Step 3. Double click the given executable to run the program

TAB EXPLAINATION:
1. Create New Files - Allows user to generate their own inputs and CSV to be ready to be written in
2. Sorting Tests - Perform a sorting test based on the given input and will generate a CSV or write on the given CSV
3. Searching Tests - Perform a searching test based on the given input and will generate a CSV or write on the given CSV
4. Files - Display what is inside the file
5. Graphs - Display the performance of the algorithm visually

PROJECT WAS BUILT ON THE DEPENDENCIES:
1. JDK 25
2. JavaFX SDK 27.0.1

KEY NOTES:
1. The files list on the left hand side bar in the GUI is included in the directories below:
	a. CSV files: data/CSV_files
	b. Auto Input files: data/inputs
	c. Sorted files: data/sorted_files
	d. User generated inputs: data/user_files
2. If user would want to have their own files, they must have the following parameters
	a. .txt file
	b. NOT empty
	c. An integer
	d. Every new line must contain an integer
	Example .txt input:
	1
	2
	3
	...

EXTRA CREDIT
1. Optimized Bubble Sort
2. Iterative and Recursive methods of searching algorithms
3. An automated test run option
4. JavaFX GUI