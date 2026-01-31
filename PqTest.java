/*
Name: Gavin Goodman 
Class: CSCI - C343 Data Structures
Date: Nov 23, 2025
Program Name: Programming Assignment #3 - Heaps

General Description:
This program, named PqTest, provides an array implementation of a binary heap. 
This binary heap is being implemented with the minimum number as the root of the 
heap. Specifically, it will put the most urgent priority at the top of the heap.
Within the program, there is a PqTest class, a PriorityQueue class, and a
Job class. Using the combination of these classes, we are able to utilize and
implement a general binary heap utilizing a queue style with upheapping and 
downheapping. The PqTest class is the driver in the program, has a switch 
statement in the main method to that responds to the users operations selections
that are printed and asks for an integer by the user in the printMenu method.
The PriorityQueue class is the container class and the main working processes
of the heap. It houses the enqueue, dequeue, peek, peekPriority, clear, size,
and isEmpty methods that will be used and executed in the main method based on
the user's choice of operation. Lastly, the Job class is contructed since it 
will be the array type in the heap operations along with housing the task and
priority number variables with the accessor and mutator methods to retrieve and
alter these variables. Lastly, it has a two argument constructor which allows
the user to create a new job object when inserting a task and priority integer
with it. Overall, the program is used to create a heap using an array to 
implement it. This array is a an array of objects, specifically Job objects. 
*/

import java.util.Scanner;                                                                                               // import scanner to 
                                                                                                                        // allow terminal input
public class PqTest {
    /*
    The PqTest class is the main class for user interation in this program. It
    is where the user is allowed to execute and use the program and the other
    classes allow for the operations the user selects to be executed. In this 
    class, there is a main method and a printMenu method. The main class will
    initialize the Priority Queue and provides the user with an interface and 
    instructions on how to navigate the menu and utilize the heap. This class 
    also allows the user to terminate the program by selection 0, which is a
    menu selection option. The second method, printMenu, in this class is used 
    to accept the users choice of operation and print the menu for the user. 
    */
    
    public static void main(String[] args) {
        /*
        This method is the driver of the program. It has a scanner input to
        allow the user to make a selection based on the printed menu choices. 
        Additionally, a no-arg PriorityQueue is created to be in use with
        the int menuSelection to utilize the users input from the printMenu
        method. These two things combined will enable the PriorityQueue class
        to be utilized to do all the heap functions listed in the menu choices. 
        In order to allow numerous menu selections, we utilize a do-while which
        also has a switch statement with each case being a heap operation except
        for case 0 which terminates the program. Each case will call a method 
        from the priority queue class to edit or retrieve information on the
        heap outside of the quit case. For the enqueue case specifically, it 
        will ask the user to input the task and priority level of the task and
        use the enqueue method with that information to make a new Job object.
        The object will then be added to the heap. This process of doing the 
        menu with selections makes the user heap operation process robust and 
        fluid and allows the user to operate the heap until they choose to quit. 
        */
        
        Scanner input = new Scanner(System.in);                                                                         // input Scanner to 
        PriorityQueue heap = new PriorityQueue();                                                                       // allow user input
        int menuSelection;                                                                                              // Empty PriorityQueue
                                                                                                                        // heap initialized and int
                                                                                                                        // menuSelection created.
        do {                                                                                                            // do-while loop start
            menuSelection = printMenu(input);                                                                           // Uses menuSelection
                                                                                                                        // to start printMenu
            
            switch (menuSelection) {                                                                                    // switch for menuSelection 
                                                                                                                        // calls methods for heap
                case 0:                                                                                                 // case 0 terminates the
                    System.out.println("\nExiting application. Have a good day!");                                      // priority queue application
                    break;                                                                                              // breaks case 3 choice
                case 1:                                                                                                 // case 1 is the enqueue.
                    input.nextLine();                                                                                   // consumes leftover chars.
                    System.out.println("\nPlease enter a task: ");                                                      // asks user to enter a
                    String task = input.nextLine();                                                                     // task as a String variable.
                                                                                                                        
                    int priority = 0;                                                                                   // initializes an int priority
                                                                                                                        // while loop for if priority
                    while (priority <=0) {                                                                              // is less than or equal to
                        System.out.println("\nPlease enter tasks priority as an integer (lower is more urgent): ");     // 0. Asks user to input a
                        priority = input.nextInt();                                                                     // priority int. If statement
                                                                                                                        // for if input is less than
                        if (priority <= 0) {                                                                            // or equal to 0, asks user 
                            System.out.println("Please enter an integer greater than 0.");                              // to enter an integer greater
                        }                                                                                               // than 0 and continues. 
                    }
                    heap.enqueue(task, priority);                                                                       // calls enqueue method for
                    break;                                                                                              // for input task and priority.
                case 2:                                                                                                 // and breaks case 1. Case 2
                    heap.dequeue();                                                                                     // begins, calls dequeue 
                    break;                                                                                              // method, breaks case 2.
                case 3:                                                                                                 // case 3 is the peek method
                    heap.peek();                                                                                        // peeks root of heaps task.
                    break;                                                                                              // breaks case 3 switch. 
                case 4:                                                                                                 // case 4 calls peekPriority
                    heap.peekPriority();                                                                                // method. Returns roots int
                    break;                                                                                              // priority and breaks case 4.
                case 5:                                                                                                 // Case 5 is the clear method.
                    heap.clear();                                                                                       // This clears the active heap.
                    break;                                                                                              // Breaks case 5 switch. 
                case 6:                                                                                                 // Case 6 calls size method
                    heap.size();                                                                                        // Returns size of active.
                    break;                                                                                              // heap. Breaks case 6.
                case 7:                                                                                                 // Case 7 calls isEmpty method.
                    heap.isEmpty();                                                                                     // Returns true or false for
                    break;                                                                                              // if active heap is empty.
                default:                                                                                                // breaks case 7 switch.
                    System.out.println("\nPlease enter an integer of 0-7.");                                            // Default switch has user
            }                                                                                                           // continue menuSelection 
        }                                                                                                               // until user inputs 0-7.
        while (menuSelection != 0);
    }
    
    public static int printMenu(Scanner input) {
        /*
        This class is simply used to print a menu and accept a selection from
        the user. It is a one argument method with a Scanner input variable. This
        will be used to let the user choose which of the following printed menu
        items they want to do on the heap. The rest of the method is simply
        printing options for the user to select to do within the program. The
        selections are exit program, enqueue, dequeue, peek task, peek priority, 
        clear the heap of elements, return number of tasks currently present
        in the heap, and to tell us if the priority queue is empty or not. In
        order for the user to access the menu properly, they must input an int. 
        */
                                                                                                                        
        System.out.println("\nType a choice from the menu: ");                                                          // prints and displays the
        System.out.println("\n0)  EXIT the program.");                                                                  // menu for the user to
        System.out.println("1)  Enqueue a task.");                                                                      // choose an operation from.
        System.out.println("2)  Dequeue a task.");                                                                      // Asks user for input to
        System.out.println("3)  Peek at the most urgent task.");                                                        // select an operation to 
        System.out.println("4)  Peek at the priority of the most urgent task.");                                        // perform on the heap.
        System.out.println("5)  Clear the queue of all elements.");                                                     
        System.out.println("6)  Return the number of tasks in the queue.");                                             
        System.out.println("7)  Determine if the queue if empty.");                                                     
        int choice = input.nextInt();                                                                                   // creates int choice for
        return choice;                                                                                                  // user input and returns
    }                                                                                                                   // choice the user made.
    
}

class PriorityQueue {
    /*
    The PriorityQueue class is the container class for all of the operations 
    needed for the program to perform the heap with some extra tracking methods.
    This class has three variables, one that initializes the CAPACITY (size) of
    the heap, one that tracks the number of elements in the heap (count), and 
    another that initializes an array of Job objects from the Job class (jobs).
    This class has a no argument constructor along with an two argument enqueue
    method, dequeue method, peek method, peekPriority method, clear method, 
    size methods, isEmpty method and utilizes a downHeap and upHeap method.
    These methods either allow for manipulation of the heap in the menu or they
    allow for information on the current heap within the Priority Queue call.
    */
                                                                                                                        // int CAPACITY initiated.
    private static final int CAPACITY = 10;                                                                             // used for heap max size.
    private int count;                                                                                                  // initializes int count 
    private Job jobs[];                                                                                                 // Job jobs[] initialized
    
    public PriorityQueue() {
        
        /*
        This is a no-arg constructor for the PriorityQueue class. This will
        initialize the jobs array to a size of CAPACITY + 1 to have a heap
        array that will begin at index 1. The next variable is count set to 0.
        */
        
        jobs = new Job[CAPACITY + 1];                                                                                   // initializes an Job object
        count = 0;                                                                                                      // array with CAPACITY + 1 size.
    }                                                                                                                   // initializes int count to 0.
    
    public void enqueue(String task, int priority) {
        /*
        This method is used to enqueue, or insert, an element into the heap.
        To start, this we will check to see if the heap is full using the 
        count variable and CAPACITY, which will let the user know it is after
        they try to enqueue a task with a priority. If not full, it will insert 
        the new Job object at the end/bottom of the heap and call upHeap on the
        object to maintain the minimum heap property. This case 1 of the switch.
        */
        
        if (count >= CAPACITY) {                                                                                        // checks if heap count is
            System.out.println("\nNo enqueue can be performed, heap is full.");                                         // equal to or greater than
            return;                                                                                                     // CAPACITY of heap. Lets the  
        }                                                                                                               // user know if heap is full
                                                                                                                        // and cannot perform enqueue.
        Job newJob = new Job(task, priority);                                                                           // Returns control to user if so.
        jobs[++count] = newJob;                                                                                         // Creates new job object with
        upHeap(count);                                                                                                  // user input task and priority.
    }                                                                                                                   // Inserts at incremented index
                                                                                                                        // of job array and calls upHeap
                                                                                                                        // on the index Job is inserted.
    public String dequeue() {
        /*
        This method is the opposite of the enqueue method, being the dequeue or
        remove method from the heap. This operation will remove the root of 
        the heap and return it to the user in a statement. It will check if the
        heap is empty using the count variable, which returns a message stating
        the operation cannot be done if true. If the heap isn't empty, it will
        remove the root, bring the last element to the top, and call downHeap
        to maintain the minimum heap property. This is case 2 in the switch.
        */
        
        if (count == 0) {                                                                                               // Checks if count in heap
            System.out.println("\nNo dequeue can be performed, heap is empty.");                                        // is currently 0. If so,
            return null;                                                                                                // states operation cannot 
        }                                                                                                               // be done and returns null.
        
        Job doneTask = jobs[1];                                                                                         // If count != 0, doneTask
        jobs[1] = jobs[count--];                                                                                        // variable created at root.
        downHeap(1);                                                                                                    // sets index 1 equal to a
        System.out.println("\nTask being removed is: " + doneTask.getTaskName());                                       // decremented jobs index count.
        return doneTask.getTaskName();                                                                                  // returns and prints dequeued
    }                                                                                                                   // String task of the root.
    
    
    public String peek() {
        /*
        This method is the peek method and is similar to the dequeue method 
        without the removal part. This method will retrieve the root of the 
        heap and print to the user the current, most urgent task of the heap.
        This method, again, will check to see if the heap is empty before it
        peeks the top element. If the heap is empty, it will notify the user, 
        if it is not empty, it will print the highest priority task and return
        the root of the heaps task. This is case 3 in the switch statement.  
        */
        
        if (count == 0) {                                                                                               // Checks if count in heap
            System.out.println("\nThere are no tasks in the list.");                                                    // is currently 0. If so, 
            return null;                                                                                                // states there are no 
        }                                                                                                               // tasks in the current list.
                                                                                                                        // Returns null in this case.
        System.out.println("\nHighest priority task: " + jobs[1].getTaskName());                                        // If not empty, will return
        return jobs[1].getTaskName();                                                                                   // and print roots String task.
    }
    
    
    public int peekPriority() {
        /*
        This method is very similar to the peek method before it, but instead 
        focuses on returning the priority integer of the task instead of the 
        task name. This is executed by looking at the root again. First, it 
        will see if the heap is empty, notifying the user if it is empty. If
        the heap is not empty, if will get the priority integer associated with
        the root Job object in the heap. This is case 4 in the switch statement.
        */
        
        if (count == 0) {                                                                                               // Checks if count in heap
            System.out.println("\nThere are no tasks in the list.");                                                    // is currently 0. If so,
            return -1;                                                                                                  // states there are no tasks
        }                                                                                                               // in heap and returns -1.
                                                                                                                    
        System.out.println("\nThe highest priority task has priority: " + jobs[1].getPriority());                       // If not empty, will return                 
        return jobs[1].getPriority();                                                                                   // and print roots int priority.
    }
    
    
    public void clear() {
        /*
        This method is a pretty straight-forward one. It simply clears the heap.
        It uses a for-loop to iterate through the heap and goes into the jobs
        array of objects and sets them all to null. This will empty the elements
        tasks and priorities and will reset the count to 0 to clear the heap.
        */
        
        for(int i = 1; i <= count; i++){                                                                                // uses a for-loop, initializing
            jobs[i] = null;                                                                                             // int i. Uses i to increment
        }                                                                                                               // until count is met, each loop
                                                                                                                        // sets current index to null.
        count = 0;                                                                                                      // After loop, sets count to 0
        System.out.println("\nTask list has been cleared.");                                                            // and prints heap is cleared.
    }
    
    
    public int size() {
        /*
        This is the method that returns the current size of the heap. In order
        to do this, we simply utilize the count variable that is edited when the
        enqueue, dequeue, and the clear methods are called. This method simply
        will print out and return the current size of the heap to the user.
        */
        
        System.out.println("\nThe current size of the heap is: " + count);                                              // Prints current count of heap.
        return count;                                                                                                   // Returns count to the user. 
    }
    
    
    public boolean isEmpty() {
        /*
        This method checks to see if the heap is empty or not using the count 
        variable. If count is equal to 0, then the method call will print that
        the heap is empty. Otherwise, it will state that the heap is not empty.
        */
        
        if (count == 0) {                                                                                               // Checks if count in heap
            System.out.println("\nTask list is empty.");                                                                // is currently 0. If so, 
            return true;                                                                                                // states task list is empty
        }                                                                                                               // and returns true to user. 
        
        System.out.println("\nTask list is not empty.");                                                                // If count is not 0, states
        return false;                                                                                                   // task list is not empty
    }                                                                                                                   // and returns false to user.
    
    
    public void downHeap(int k) {
        /*
        This is the downHeap method, that goes hand in hand with the dequeue
        method as explained earlier. This is the operation used to keep the heap
        as a heap with the minimum root property. This method takes the root, or
        index k and compares it to the smaller of its two possible children. K
        will then continue to move down until it is in the proper position that
        maintains the heap. It will stop once no child node is smaller than k.
        */
        
    Job v = jobs[k];                                                                                                    // Initializes Job v = jobs[k]
    int j;                                                                                                              // Creates int j variable.
                                                                                                                        // while loop, for index k 
    while (k <= count/2) {                                                                                              // less than or equal to count/2
        j = k + k;                                                                                                      // sets j to k+k. If statement
        if (j < count && jobs[j].getPriority() > jobs[j + 1].getPriority())                                             // runs while j < count and 
            j++;                                                                                                        // while getPriority of j is
                                                                                                                        // greater than following index.
        if (v.getPriority() <= jobs[j].getPriority())                                                                   // increments j. Breaks while
            break;                                                                                                      // if v.getPriority is less than
                                                                                                                        // or equal to jobs[j].getPriority.
        jobs[k] = jobs[j]; k = j;                                                                                       // swaps indices k and j and swaps
     }                                                                                                                  // k and j themselves. Then is set
    jobs[k] = v;                                                                                                        // new jobs[k] to v to downHeap.
    }
    
    
    public void upHeap(int k) {
        /*
        This is the upHeap method and goes with the enqueue method. This method
        also restores the minimum heap property in this data structure. This 
        method uses k again but will compare the inserted element to the parent
        continue to move it upward until its proper position to ensure heap
        integrity is met. It uses the sentinel at position 0 to bounds check.
        */
        
        Job v;                                                                                                          // Creates a Job v variable.
        v = jobs[k];                                                                                                    // Initializes v to jobs[k].
        jobs[0] = new Job("Sentinal", Integer.MIN_VALUE);                                                               // Creates a sentinel at jobs[0]
                                                                                                                        // with new Job at IntMIN. While
        while (jobs[k/2].getPriority() >= v.getPriority()) {                                                            // loop runs jobs[k/2].getPriority 
            jobs[k] = jobs[k/2];                                                                                        // is >= v.getPriority, jobs[k] will
            k = k/2;                                                                                                    // equal jobs[k/2] and k = k/2, 
        }                                                                                                               // swapping the indices in jobs[].
        jobs[k] = v;                                                                                                    // Sets jobs[k] = v after operations.
    }
}


class Job {
    /*
    This is a class that we will use to create an object to be what we are 
    using to create the levels of the heap. This class, thinking of them as
    node, will store the information on the priority number and the task String.
    There are two variables, int priority and String taskName that need to be 
    used to create the Job object. There is one two-argument constructor along
    with accessor and mutator methods for each of the variable types present. 
    The constructor can also be adapted to be a no-argument constructor by
    utilizing a setPriority and setTaskName in the enqueue method but works with
    this constructor too because the task should not be mutated after creation.
    */
    
    private int priority;                                                                                               // initializes int priority
    private String taskName;                                                                                            // initializes String taskName
    
    public Job(String task, int priorityNum) {
        /*
        This is a two argument constructor to create a job object to store in
        the heap. This will set the variable taskName to task and priority to
        priorityNum in order to complete and add a new Job object to the heap.
        */
        
        taskName = task;                                                                                                // sets taskName to String task
        priority = priorityNum;                                                                                         // sets priority to int priorityNum
    }
    
    
    public int getPriority() {
        /*
        This is an accessor method for the priority variable in the Job class.
        This method will return the priority integer of the called Job object. 
        */
     
        return priority;                                                                                                // returns priority of Job object.
    }
    
    
    public String getTaskName() {
        /*
        This is an accessor method for the taskName variable in the Job class.
        This method will return the taskName String of the called Job object.
        */
        return taskName;                                                                                                // returns taskName of Job object.
    }
    
    
    public void setPriority(int val) {
        /*
        This is the mutator method for the priority variable in the Job class.
        The intent of this method is to change the integer associated with 
        the task priority if or when needed. It can also be used to input the
        desired priority of the Job object at time of creation in the enqueue.
        */
        
        priority = val;                                                                                                 // sets a priority to a Job object.
    }
    
    
    public void setTaskName(String tname) {
        /*
        This is the mutator method for the taskName variable in the Job Class.
        The intent of this method is to change the taskName string associated
        with the taskName if needed. It can also be used to input the desired
        taskName String of the Job object at the time of creation in enqueue.
        */
        
            taskName = tname;                                                                                           // sets a taskName to a Job object.
    } 
}


