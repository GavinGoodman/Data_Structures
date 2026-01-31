/*
Name: Gavin Goodman
Class: CSCI - C343 Data Structures
Date: Oct 25 2025
Program Name: Programming Assignment #2 - SortingAlgorithms

General Description:
This program, named SortingAlgorithms, has the main purpose of sorting a dynamic
array using bubble sort, selection sort, insertion sort, and quick sort. There 
is one class with six methods, the main SortingAlgorithms class holds all
methods and the main method is where the bulk of the work of the program is 
done, the bubble sort method, the selection sort method, the insertion sort 
method, the quick sort method and the merge sort method. In this program, a 
file must be used to populate the array to sort. A user will simply input 
the file name and the data size of that file and the program will create two 
arrays, one with the unsorted data and another copy of that before each sort 
to sort, with that information to call and give duration times of each sort. 
The user than can exit the program of continue to use the already sorted array 
to add 10 more random elements and see how long each sort takes for an almost 
sorted array. Within each sort method outside of insertion and merge sort, there 
is a swap step to complete the sorts. Overall, this program creates an array 
that will be sorted by bubble sort, selection sort, insertion sort, and quick 
sort. Then the user can exit or continue to sort by adding random elements to 
the already sorted array and comparing sort times for near sorted arrays. 
*/

import java.util.Scanner;                                                                                                   // import for Scanner to                                              
import java.util.Random;                                                                                                    // allow terminal input, 
import java.util.Arrays;                                                                                                    // import Array to instantiate
import java.io.File;                                                                                                        // Arrays for use. Importing
import java.io.FileWriter;                                                                                                  // import File and FileWriter
import java.io.IOException;                                                                                                 // to create, scan and write                                                                                       
                                                                                                                            // and output files. import
                                                                                                                            // IOException to handle           
public class SortingAlgorithms {                                                                                            // errors in file handling. 
    /*
    This is the only class in the program. This class is the main and only way
    for the user to interact with the program and perform any kinds of sorts.
    The first method, main, will be the work horse of the program. This 
    method will house the inputs the user creates, scan and write the files,
    create and initialize the arrays used for the sorts, call the sorts to 
    sort the arrays, add the random elements to the arrays, and will print to 
    the terminal and control the user interface throughout the program. This 
    method terminates after the first sort if the user types yes or will 
    terminate at the end of the second sort option if that is selected. 
    */
    
    public static void main(String[] args) throws IOException  {
        /*
        As stated in the class description, the main method for this program
        houses the bulk of the work when operating this program and will be the
        driver for the program to work. This has numerous scanner inputs to 
        allow for either string implementations or integer implementations. 
        For an integer input, and int should be entered. For the string inputs,
        it will simply check to see if inputs match or the file can be found, if
        not or the file is a directory, it will allow the user to enter an 
        input again. This method will create and initialize an original array 
        using a file scan for integers and copy that array to a working array 
        to initialize and use for the bubble sort, selection sort, insertion 
        sort, and quick sort methods it will call. Before each sort, it will 
        copy the original, unsorted array back into the working array and have 
        a long startTime variable to track the sort time. After each sort is 
        complete, the end time will be marked the duration of the sort will be 
        printed along with a file copy of the sorted array. After this, the user 
        can choose to terminate the program, or continue to sort more where the 
        same sort process will be done again but with the already sorted array 
        with 10 more random elements added in the array to sort and compare 
        times again. The file scan will happen twice, once when file name is 
        entered to find the dataSize, and again after user inputs dataSize. The 
        first scan is done so if the user inputs the incorrect size of the file, 
        it can show the user the data size and ask for the input again. The second
        is done to populate the original array. The working arrays will always
        be copies of the original array, they will never be created with a scan. 
        */
       
        Scanner input = new Scanner(System.in);                                                                             // input Scanner to allow 
        boolean fileFound = false;                                                                                          // terminal input. Instantiating
        boolean numInput = false;                                                                                           // booleans fileFound, and
        int fileSize = 0;                                                                                                   // numInput to false. 
        int fileLength = 0;                                                                                                 // Instantiating int fileSize
        File file = null;                                                                                                   // and fileLength to 0.
                                                                                                                            // Instantiating File file
                                                                                                                            // to null for file checks
        while (!fileFound) {                                                                                                // while !fileFound loop.  
            System.out.println("\nPlease enter a valid file name: ");                                                       // asks user to input file
            String fileName = input.nextLine();                                                                             // name stored as fileName.
            file = new File(fileName);                                                                                      // Sets file to new File
            if (file.exists() && !file.isDirectory()) {                                                                     // with fileName and sees                                                                                         
                Scanner preScan = new Scanner(file);                                                                        // if that file exists.                                              
                while (preScan.hasNextInt()) {                                                                              // Creates Scanner preScan
                    preScan.nextInt();                                                                                      // with while loop scanning
                    fileLength++;                                                                                           // file to get the file length.
                }                                                                                                           // Will increment fileLength
                preScan.close();                                                                                            // Closes preScan scanner. 
                fileFound = true;                                                                                           // Ends while loop and sets
            }                                                                                                               // fileFound to true to stop
            else {                                                                                                          // the outer while loop. 
                System.out.println("File does not exist. Try again.");                                                      // else statement to have
            }                                                                                                               // user reinput a file name
        }                                                                                                                   // if file is not found. 
            
                                                                                                                            // while loop to run while
        while (!numInput) {                                                                                                 // numInput is false. User
            System.out.println("\nPlease enter the size of the data set: ");                                                // is asked to enter file size.
            if (input.hasNextInt()) {                                                                                       // If statement to ensure user
                fileSize = input.nextInt();                                                                                 // inputs an integer stored        
                if (fileSize > 0 && fileSize == fileLength) {                                                               // as fileSize. Inner if
                    numInput = true;                                                                                        // statement to check if fileSize
                }                                                                                                           // is > 0 and equal to fileLength.               
                else  {                                                                                                     // Stops while loop if true.
                    System.out.println("Input must be a positive integer and equal to files max size.");                    // Else statement has user 
                    System.out.println("This files max size is: " + fileLength);                                            // reinput fileSize and shows
                }                                                                                                           // user fileLength that was
                                                                                                                            // found earlier using preScan.
            } 
            else {                                                                                                          // Outer else statement has
                System.out.println("Please enter a whole number.");                                                         // user enter an int variable 
                input.next();                                                                                               // if initial attempt was not 
            }                                                                                                               // inputted as an integer.
        }
                                                                                                                            // Instantiates original array    
                                                                                                                            // with size equal to fileSize
        int originalArray[] = new int[fileSize];                                                                            // variable. This will be the
                                                                                                                            // array we use to copy our
                                                                                                                            // working array from for sorts.                                                            
        Scanner scanFile = new Scanner(file);                                                                               // Scanner scanFile to scan
        for (int i = 0; i < fileSize; i++) {                                                                                // elements from file into 
            if (scanFile.hasNextInt()) {                                                                                    // the original array.  
                originalArray[i] = scanFile.nextInt();                                                                      // Inputs scanned nextInt to
            }                                                                                                               // original array for use. 
        }
        scanFile.close();                                                                                                   // Closes the scanner. 
        
                                                                                                                            // Instantiates workingArray.
        int workingArray[] = new int[fileSize];                                                                             // Size for array is fileSize.
        System.arraycopy(originalArray, 0, workingArray, 0, fileSize);                                                      // Copies contents of original
                                                                                                                            // array into the workingArray. 
                                                                                                                                                            
        System.out.println("\nSorting file, please be patient.");                                                           // Tells user data is sorting.                
         
                                                                                                                            
        long startTime = System.currentTimeMillis();                                                                        // Instantiates long startTime
        bubbleSort(workingArray,fileSize);                                                                                  // variable in milliseconds.
        long endTime = System.currentTimeMillis();                                                                          // Calls bubbleSort method with
        long duration = (endTime - startTime);                                                                              // workingArray and fileSize.
        System.out.println("\nThe time to complete the bubble sort was " + duration + " milliseconds");                     // Instantiates long endTime and
        FileWriter writer = new FileWriter("bubblesort.dat");                                                               // instantiated duration by
        for (int x : workingArray) {                                                                                        // subtracting start and end times. 
            writer.write(x + "\n");                                                                                         // Prints duration. Creates
        }                                                                                                                   // FileWriter writer and
        System.out.println("The values sorted by bubble sort have been written to the file bubblesort.dat");                // creates a bubblesort.dat
        writer.close();                                                                                                     // file with bubble sorted
                                                                                                                            // array using a for loop.
                                                                                                                            // Writer is then closed.                        
        System.arraycopy(originalArray, 0, workingArray, 0, fileSize);                                                      // Original unsorted array
        startTime = System.currentTimeMillis();                                                                             // is copied to workingArray.
        selectionSort(workingArray, fileSize);                                                                              // startTime called again with
        endTime = System.currentTimeMillis();                                                                               // selectionSort called using
        duration = (endTime - startTime);                                                                                   // workingArray and fileSize. 
        System.out.println("\nThe time to complete the selection sort was " + duration + " milliseconds");                  // endTime and duration called
        writer = new FileWriter("selectionsort.dat");                                                                       // again. Duration for selection
        for (int x : workingArray) {                                                                                        // sort printed. File writer 
            writer.write(x + "\n");                                                                                         // uses for loop to print 
        }                                                                                                                   // sorted array to selectionsort.dat.
        System.out.println("The values sorted by selection sort have been written to the file selectionsort.dat");          // Lets user know file is
        writer.close();                                                                                                     // written and writer closes.
        
        
        System.arraycopy(originalArray, 0, workingArray, 0, fileSize);                                                      // Original unsorted array
        startTime = System.currentTimeMillis();                                                                             // is copied to workingArray.
        insertionSort(workingArray, fileSize);                                                                              // startTime called again with
        endTime = System.currentTimeMillis();                                                                               // insertionSort called using
        duration = (endTime - startTime);                                                                                   // workingArray and fileSize.
        System.out.println("\nThe time to complete the insertion sort was " + duration + " milliseconds");                  // endTime and duration called
        writer = new FileWriter("insertionsort.dat");                                                                       // again. Duration for insertion
        for (int x : workingArray) {                                                                                        // sort printed. File writer
            writer.write(x + "\n");                                                                                         // uses for loop to print 
        }                                                                                                                   // sorted array to insertionsort.dat.
        System.out.println("The values sorted by insertion sort have been written to the file insertionsort.dat");          // Lets user know file is
        writer.close();                                                                                                     // written and writer closes.
        
        
        System.arraycopy(originalArray, 0, workingArray, 0, fileSize);                                                      // Original unsorted array
        startTime = System.currentTimeMillis();                                                                             // is copied to workingArray.
        quickSort(workingArray, 0, fileSize - 1);                                                                           // startTime called again with
        endTime = System.currentTimeMillis();                                                                               // quickSort is called using
        duration = (endTime - startTime);                                                                                   // workingArray, 0, and fileSize-1.
        System.out.println("\nThe time to complete the quick sort was " + duration + " milliseconds");                      // endTime and duration called
        writer = new FileWriter("quicksort.dat");                                                                           // again. Duration for quick
        for (int x : workingArray) {                                                                                        // sort printed. File writer
            writer.write(x + "\n");                                                                                         // uses for loop to print 
        }                                                                                                                   // sorted array to quicksort.dat.
        System.out.println("The values sorted by quick sort have been written to the file quicksort.dat");                  // Lets user know file is
        writer.close();                                                                                                     // written and writer closes.
        
        
        System.arraycopy(originalArray, 0, workingArray, 0, fileSize);                                                      // Original unsorted array
        startTime = System.currentTimeMillis();                                                                             // is copied to workingArray.
        mergeSort(workingArray, 0, fileSize - 1);                                                                           // startTime called again with
        endTime = System.currentTimeMillis();                                                                               // mergeSort is called using
        duration = (endTime - startTime);                                                                                   // workingArray, 0, and fileSize-1.
        System.out.println("\nThe time to complete the merge sort was " + duration + " milliseconds");                      // endTime and duration called
        writer = new FileWriter("mergesort.dat");                                                                           // again. Duration for merge
        for (int x : workingArray) {                                                                                        // sort printed. File write
            writer.write(x + "\n");                                                                                         // uses for loop to print
        }                                                                                                                   // sorted array to mergesort.dat.
        System.out.println("The values sorted by merge sort have been written to the file mergesort.dat");                  // Lets user know file is
        writer.close();                                                                                                     // written and writer closes.
                                                                                                                            
        
        System.out.println("\nWould you like to exit the program or continue?");                                            // Prompts user to quit
        System.out.println("Enter yes to quit, enter anything else to continue: ");                                         // program or continue.
        String choice = input.next();                                                                                       // Instantiates String choice
        if (choice.equalsIgnoreCase("yes")) {                                                                               // If user enters yes, the
            System.out.println("\nExiting application. Thank you!");                                                        // program will exit and end
            System.exit(0);                                                                                                 // If user enters any other
        }                                                                                                                   // input, the application
        else {                                                                                                              // will continue running. 
            System.out.println("\nContinuing application!");
        }
        
        System.out.println("\nSorting sorted data array with 10 random integers added.");                                   // Initiates next sort phase.  
                                                                                                                            // workingSorted array and       
        int workingSorted[] = new int[fileSize + 10];                                                                       // workingRandom array and
        int workingRandom[] = new int[fileSize + 10];                                                                       // both with size fileSize + 10.
                                                                                                                            // Copies sorted workingArray to 
        System.arraycopy(workingArray, 0, workingSorted, 0, fileSize);                                                      // workingSorted to be used. 
        
        Random random = new Random(System.currentTimeMillis());                                                             // Random object created with
        for (int i = fileSize; i < workingSorted.length; i++) {                                                             // seed of currentTimeMillis().
            workingSorted[i] = random.nextInt(10000);                                                                       // uses for loop with i starting
        }                                                                                                                   // from fileSize to workingSorted's
                                                                                                                            // length, adding a random int
                                                                                                                            // from number 0 to 9999.
        System.arraycopy(workingSorted, 0, workingRandom, 0, fileSize + 10);                                                // Copies workingSorted array to
                                                                                                                            // workingRandom array for sorting. 
        
        startTime = System.currentTimeMillis();                                                                             // startTime variable called
        bubbleSort(workingRandom, workingRandom.length);                                                                    // again. bubbleSort called
        endTime = System.currentTimeMillis();                                                                               // using workingRandom and 
        duration = (endTime - startTime);                                                                                   // workingRandom.length. endTime
        System.out.println("\nThe time to complete the random bubble sort was " + duration + " milliseconds");              // and duration are called.
        writer = new FileWriter("bubblesort2.dat");                                                                         // Duration for bubbleSort2 is
        for (int x : workingRandom) {                                                                                       // printed and a file writer
            writer.write(x + "\n");                                                                                         // creates the bubblesort2.dat
        }                                                                                                                   // file that prints the new
        System.out.println("The values sorted by random bubble sort have been written to the file bubblesort2.dat");        // sorted array with random
        writer.close();                                                                                                     // elements and writer closes.
        
        
        System.arraycopy(workingSorted, 0, workingRandom, 0, fileSize + 10);                                                // workingSorted unsorted random
        startTime = System.currentTimeMillis();                                                                             // array copied to workingRandom
        selectionSort(workingRandom, workingRandom.length);                                                                 // again. startTime variable called
        endTime = System.currentTimeMillis();                                                                               // again. selectionSort called
        duration = (endTime - startTime);                                                                                   // using workingRandom and
        System.out.println("\nThe time to complete the random selection sort was " + duration + " milliseconds");           // workingRandom.length. endTime
        writer = new FileWriter("selectionsort2.dat");                                                                      // and duration are called.
        for (int x : workingRandom) {                                                                                       // Duration for selectionSort2 is
            writer.write(x + "\n");                                                                                         // printed and a file writer
        }                                                                                                                   // creates the selectionsort2.dat
        System.out.println("The values sorted by random selection sort have been written to the file selectionsort2.dat");  // file that prints the new
        writer.close();                                                                                                     // sorted array with random
                                                                                                                            // elements and writer closes.
        
        System.arraycopy(workingSorted, 0, workingRandom, 0, fileSize + 10);                                                // workingSorted unsorted random
        startTime = System.currentTimeMillis();                                                                             // array copied to workingRandom
        insertionSort(workingRandom, workingRandom.length);                                                                 // again. startTime variable called
        endTime = System.currentTimeMillis();                                                                               // again. insertionSort called
        duration = (endTime - startTime);                                                                                   // using workingRandom and
        System.out.println("\nThe time to complete the random insertion sort was " + duration + " milliseconds");           // workingRandom.length. endTime
        writer = new FileWriter("insertionsort2.dat");                                                                      // and duration are called.
        for (int x : workingRandom) {                                                                                       // Duration for insertionSort2 is
            writer.write(x + "\n");                                                                                         // printed and a file writer
        }                                                                                                                   // creates the insertionsort2.dat
        System.out.println("The values sorted by random insertion sort have been written to the file insertionsort2.dat");  // file that prints the new
        writer.close();                                                                                                     // sorted array with random
                                                                                                                            // elements and writer closes.
        
        System.arraycopy(workingSorted, 0, workingRandom, 0, fileSize + 10);                                                // workingSorted unsorted random
        startTime = System.currentTimeMillis();                                                                             // array copied to workingRandom
        quickSort(workingRandom, 0, workingRandom.length - 1);                                                              // again. startTime variable called
        endTime = System.currentTimeMillis();                                                                               // again. quickSort called using
        duration = (endTime - startTime);                                                                                   // workingRandom, 0, workingRandom's
        System.out.println("\nThe time to complete the random quick sort was " + duration + " milliseconds");               // length minus 1. endTime and 
        writer = new FileWriter("quicksort2.dat");                                                                          // duration are called with duration
        for (int x : workingRandom) {                                                                                       // for quickSort2 being printed
            writer.write(x + "\n");                                                                                         // and a file writer creates the
        }                                                                                                                   // quicksort2.dat file that 
        System.out.println("The values sorted by random quick sort have been written to the file quicksort2.dat");          // prints the new sorted array
        writer.close();                                                                                                     // with random elements and
                                                                                                                            // the writer will close. 
                                                                                                                            
        System.arraycopy(workingSorted, 0, workingRandom, 0, fileSize + 10);                                                // workingSorted unsorted random
        startTime = System.currentTimeMillis();                                                                             // array copied to workingRandom
        mergeSort(workingRandom, 0, workingRandom.length - 1);                                                              // again. startTime variable called
        endTime = System.currentTimeMillis();                                                                               // again. mergeSort called using
        duration = (endTime - startTime);                                                                                   // workingRandom, 0, workingRandom's
        System.out.println("\nThe time to complete the random merge sort was " + duration + " milliseconds");               // length minus 1. endTime and
        writer = new FileWriter("mergesort2.dat");                                                                          // duration are called with duration
        for (int x : workingRandom) {                                                                                       // for mergeSort2 being printed
            writer.write(x + "\n");                                                                                         // and a file writer creates the
        }                                                                                                                   // mergesort2.dat file that
        System.out.println("The values sorted by random merge sort have been written to the file mergesort2.dat");          // prints the new sorted array
        writer.close();                                                                                                     // with random elements and
                                                                                                                            // the writer will close. 
        
        System.out.println("\nOperations complete! Thank you!");                                                            // Applications run it complete. 
        
    }   
       
    
    public static void bubbleSort(int data[], int size) {
        /*
        This method is used to perform the bubble sort as it is called in the 
        main method. The parameters for this method are int data[] and int size. 
        This method works, performing the bubble sort, by going through the 
        entire length of the array in the first for loop, stopping once it is 
        complete and also will store the element that locks into the last 
        position after each pass. The inner for loop will sort the remaining 
        unsorted portion by starting at zero. However, the sorting of this 
        array is done with the length of array size minus i minus 1 of the 
        array after an element is locked into place after each pass. The if 
        statement inside the inner for loop will than compare one unsorted 
        elements to the unsorted element on its right and swap them if the left 
        element is greater than the right element. This sort will sort the array 
        in the array in ascending order (lowest to highest) for the data entered.
        */
        for (int i = 0; i < size - 1; i++) {                                                                                // for loop instantiates int
            for (int j = 0; j < size - i - 1; j++) {                                                                        // i and goes through each
                if (data[j] > data[j + 1]) {                                                                                // element of an array. The
                    int temp = data[j];                                                                                     // next for loop goes through
                    data[j] = data[j + 1];                                                                                  // unsorted portion with
                    data[j + 1] = temp;                                                                                     // int j. if data[j] >
                }                                                                                                           // data[j+1], swap them. 
            }
        }
    }
    
    public static void selectionSort(int data[], int size) {
        /*
        This method is used to perform the selection sort when called to be
        done in the main method. This method uses the parameters of int data[] 
        and int size. This method works by using the first for loop to scan 
        look at each element in the array, one at a time, until it reaches 
        the end. This will lock an element at the beginning of the array after 
        each full pass. Within this outer for loop, we have the int min be 
        equal to i, which is the current index looked at in the array. It than 
        will use another for loop, the inner loop, going through the array 
        portion that is not sorted. This is done by creating an int j that will 
        be i + 1 and move through the rest of the array until it reaches the 
        end. If an element that is looked at in the unsorted portion of the 
        array is less than min, the new min will be the j index that was 
        looked at. After this inner for loop is complete, the new min index 
        will swap with the current i index in the array. This will lock that 
        element into place and this will continue until the array is fully 
        sorted. This array sorts in ascending order (lowest to highest).
        */
        
        for (int i = 0; i < size - 1; i++) {                                                                                // for loop instantiates int                                                  
            int min = i;                                                                                                    // i to loop array length
            for ( int j = i + 1; j < size; j++) {                                                                           // int min will equal i.
                if (data[j] < data[min])                                                                                    // inner loop starts to 
                    min = j;                                                                                                // the right of i and goes
            }                                                                                                               // the length of the array
            int temp = data[i];                                                                                             // if data[j] < data[min] 
            data[i] = data[min];                                                                                            // the new min is now j.
            data[min] = temp;                                                                                               // out of inner loop, swap
        }                                                                                                                   // data[i] and data[j]
    }
    
    public static void insertionSort(int data[], int size) {
        /*
        This method is used to perform the insertion sort when called by the 
        main method. This method has the parameters of int data[] and int size.
        This method starts by creating an int temp variable and an int j 
        variable. The first for loop will then initialize an int i variable 
        to 0 and use that to move through an array. This will be done until 
        the entire array is looked through and sorted. For each increment of i, 
        temp will store the current i element being looked at in the first 
        loop. Then, the second for loop will have j be equal to i to start 
        the loop, than it will see if j is the 0th element in the array and 
        if the data[i] in temp is less than the element to the left of j. If
        this is the case, it will decrement j each pass and will move to allow
        for the temp space outside the loop to be placed. This looping cycle
        will continue to take place until the array is fully sorted. The sort, 
        once again, will sort the elements in ascending order (lowest to highest).
        */                                                                                                                  // creates the int temp and
                                                                                                                            // int j variables. First
        int temp;                                                                                                           // for loops starts at
        int j;                                                                                                              // second index and looks
                                                                                                                            // through entire array.
        for (int i = 1; i < size; i++) {                                                                                    // element looked at is
            temp = data[i];                                                                                                 // declared as temp = data[i
            for (j = i; (j > 0) && (temp < data[j-1]); j--)                                                                 // Second for-loop runs,
                data[j] = data[j-1];                                                                                        // sets j to i and sees
            data[j] = temp;                                                                                                 // if element on the left
        }                                                                                                                   // is less. If it is, data[j]
    }                                                                                                                       // is set to the left element.
                                                                                                                            // Runs until sorted. Then 
    public static void quickSort(int data[], int left, int right) {                                                         // sets data[j] to temp. 
        /*                                                                                                                   
        This method is used to perform a quick sort and this implementation                                                   
        will be done recursively. The parameters for this method are int data[], 
        int left, and int right. This method creates the variable int i, j, 
        and partition to begin. To start off this algorithm, the program will
        check to see if int right is greater than in left. If this is true, 
        partition will be assigned to data[right], which will be the pivot
        element for the sort. i will equal left - 1 and j will equal right. 
        Than a for loop inside the if statement block (for (;;)) means this for
        loop will be run until the break condition is met. Within this loop, 
        there are two while loops and if statement. The first while loop
        checks to make sure data[i] is less than the partition and will 
        increment i until data[i] is greater than the partition. The second 
        while loop will check to see if data[j] is greater than the partition
        and will stop once data[j] is less than the partition. The if statement
        will break the loop and occurs when i and j are equal or cross, this
        also completes one pass. Once this cross happens, i and j indexes will
        swap positions. Returning to the original if statement and after
        leaving the for loop, the partition index element is than swapped with 
        the i index element in the array and the new subarrays are sorted 
        again using the quickSort recursion algorithm. After this sort is
        completed, the elements will be in ascending order (lowest to highest).                                              
        */                                                                                                                  
        
        int i, j;                                                                                                           // declares ints i and j.
        int partition;                                                                                                      // declares int partition.
                                                                                                                            // if statement checks if
        if (right > left) {                                                                                                 // input right > input left.
            partition = data[right]; i = left - 1; j = right;                                                               // sets partition to data[right]
                                                                                                                            // i to left - 1 and j to
            for (;;) {                                                                                                      // right. Infinite for loop
                while (data[++i] < partition);                                                                              // while loop to check i
                while (data[--j] > partition);                                                                  // with partition and
                if (i >= j) break;                                                                                          // while loop to check j
                                                                                                                            // with partition and bound 
                int temp = data[i];                                                                                         // check if statement to break
                data[i] = data[j];                                                                                          // loop and swaps i and j if      
                data[j] = temp;                                                                                             // while conditions stop.                                                                                                
            }                                                                                                               
            
            int temp = data[i];                                                                                             // swaps the data[i] and
            data[i] = data[right];                                                                                          // and data[right] after
            data[right] = temp;                                                                                             // if statement break.
            
                                                                                                                            // recursive quicksort calls
            quickSort(data, left, i - 1);                                                                                   // quick sorts left subarray
            quickSort(data, i + 1, right);                                                                                  // quick sort right subarray.
        }
    }
    
    public static void mergeSort (int a[], int l, int r) {
        /*
        This method is used to perform a recursive merge sort. The parameters
        for this method are int a[], int l, and int r. To begin, this method
        declares the variables int i, j, k, and m. Then, an if statement runs
        while r is greater than l indicatated sorted arrays when the process
        stops. During this process, m is finding the middle element of the array
        to split it, then merge sort is called on each created subarray. The
        new int b[] array is also started with the a length to help the actual
        merge process in the for loops, essentially acting like a temporary
        array. The first two for loops copy array to subarrays, using both i
        and j pointers to do so for the respective sub arrays. The last for
        loop brings back the sorted individuals elements and merges them back 
        into the original a array. It compares b[i] and b[j] and will place the
        smaller elements into the array first. The merge sort executes the
        sort by applying a divide and conquer technique and sorts the array
        into ascending order like the other sorts (lowest to highest sort). 
        */
        
        int i, j, k, m;                                                                                                     // declares ints i, j, m, k.
                                                                                                                            // if statement starts (l > r)
        if (r > l) {                                                                                                        
                                                                                                                            // m finds middle element
            m = (r + l)/2;                                                                                                  // recursive merge sort call
            mergeSort (a, l, m);                                                                                            // merge sorts left subarray
            mergeSort (a, m+1, r);                                                                                          // merge sorts right subarray
            int b[] = new int[a.length];                                                                                    // instantiates int b[] to be
                                                                                                                            // temp array for merge process
            for(i=m+1; i>l; i--)                                                                                            // for loop to copy elements
                b[i-1] = a[i-1];                                                                                            // to temp array and store
                                                                                                                            // left subarray with a[i-1].
            for(j=m; j<r; j++)                                                                                              // for loop to copy elements
                b[r + m -j] = a[j+1];                                                                                       // to temp array and store 
                                                                                                                            // right subarray with a[j+1].
            for (k = l; k <= r; k++)                                                                                        // creates a[k] to look at
                a[k] = (b[i] < b[j]) ? b[i++] : b[j--];                                                                     // elements b[i] and b[j]
        }                                                                                                                   // placing smaller element into
    }                                                                                                                       // array a[k] first to sort.
}
    