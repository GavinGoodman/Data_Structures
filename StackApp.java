/*
Name: Gavin Goodman
Class: CSCI - C343 Data Structures
Date: Sept 19 2025
Program Name: Programming Assignment #1 - StackApp

General Description:
This program, named StackApp, provides a general implementation of a Stack 
using a Linked List. There is a StackApp class, a UserStack class, and
a Node class. In using these classes within the program, we are able to 
perform general stack operation (peek, pop, and push). In this program, 
the StackApp class prints out a menu of options and asks the user to enter 
an interger to choose the operation they wish to perform. The operations 
use the UserStack class to implement the MyStack in order to perform the stack 
operations. This class has an inner class called Node which creates integer 
nodes and links them together. Overall, this program is a simple stack 
implementation using a created Linked List with a user inputting data based 
on menu options and follow the LIFO (Last-in, First-out) ideology of the stack. 
*/

import java.util.Scanner;                                                       // import Scanner to
                                                                                // allow terminal input
                                                                                
                                                            
public class StackApp {
    /*
    In this StackApp class, there is a main and userChoice method. This class 
    is the main entry point for the user to interact with the stack and 
    program. The fisrt class, main, will initialize a stack and provide the 
    process of operating the menu with the UserStack operations to have a 
    functioning stack. This class has the program terminate when selection 
    3 is decided by the user choice. The second class prints the menu and 
    accepts a user entered integer to select a menu option. 
    */

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*
        This method is the driver of the program. It has a Scanner input to 
        allow for menu the pushed item input along with initiating the menu 
        navigation based on switch statement selection. Additionally, it 
        initializes a no-arg UserStack stack and int menuChoice to be the 
        input for the method userChoice. Lastly, it has a switch statement in 
        a do-while loop to make the menu operations and interface robust to 
        access the menu to allow the stack operations based on the menu choice. 
        */
        
        Scanner input = new Scanner(System.in);                                 // input Scanner to allow
        UserStack stack = new UserStack();                                      // allow terminal input
        int menuChoice;                                                         // empty UserStack 
                                                                                // stack instantiated
                                                                                // int menuChoice created 
        do {                                                                    // do-while loop begins with
            menuChoice = userChoice(input);                                     // menuChoice starting userChoice
                                                                                // method
            
            switch(menuChoice) {                                                // switch statement for int menuChoice
                case 0:                                                         // case 0 is the push operation
                    System.out.print("Enter an integer to push: ");             // asks user to input integer to                
                    int pushDatum = input.nextInt();                            // be stored in int pushDatum
                    stack.push(pushDatum);                                      // push pushDatum onto stack 
                    System.out.println(pushDatum + " has been pushed!");        
                    break;                                                      // break case 0
                case 1:                                                         // case 1 is a pop operation
                    stack.pop();                                                // calls pop method of UserStack 
                    break;                                                      // break case 1 
                case 2:                                                         // case 2 is the peek operation
                    stack.peek();                                               // calls peek method of UserStack
                    break;                                                      // break case 2
                case 3:                                                         // case 3 terminates application
                    System.out.println("Exiting application. Have a good day!");
                    break;                                                      // breaks case 3
                default:
                    System.out.println("Please enter a valid integer (0 - 3).");// default case, handles if user
            }                                                                   // does not enter choice 0-3 as                                                                            
        }                                                                       // do-while loop operates 
        while (menuChoice !=3); 
        
        input.close();                                                          // ends loop and closes input
    }                           
    
    public static int userChoice(Scanner input) {
        /*
        This class is simply used to print the menu of choices for the user 
        to choose from to operate on the stack. It also allows and stores a 
        user inputted int choice and returns it to the system. This selection 
        is what is used in the main method operation in the switch statement. 
        */
        
        System.out.println("\nPlease enter your selection: ");                  // displays menu for 
        System.out.println("0   Push an item to the stack.");                   // application operations
        System.out.println("1   Pop an item from the stack.");                  // and asks for 
        System.out.println("2   Peek at the top of the stack.");                // user menu selection
        System.out.println("3   Quit");
        int choice = input.nextInt();                                           // creates int choice for user
        return choice;                                                          // input and returns choice
    }
    
}

class UserStack implements MyStack {
    /*
    The UserStack class is the class that implements the MyStack interface
    to have the pop, push, peek, and isEmpty stack ADT operations. It has 
    a no-arg constructor and the Node head to keep track of the top of the 
    stack. Additionally, it has the private Node inner class that allows the 
    program to access and interact with Node data and link nodes in the stack. 
    */
    
    private Node head;                                                          // stack pointer instantiated
    
    public UserStack() { 
        /*
        This method is a no-arg constructor for the UserStack class. It sets 
        the head variable to null and is used to implement an empty stack. 
        */
        
        head = null;                                                            // constructor - stack pointer
    }                                                                           // set to null
    
    private class Node {
        /*
        This is the inner class of the UserStack class. This class is 
        used to create and describe the functions of the individual 
        nodes themselves. It has two variables, value and link. The int 
        value variable stores an int data type in the node and the Node 
        link will point to the next node in the stack.
        */
        
        private int value;                                                      // int value instantiated
        private Node link;                                                      // Node link instatinated
        
        public Node(int datum){
            /*
            This is an argument constuctor for the Node class. The argument 
            for this is the int datum variable. This will allow for an input 
            to create a node with an integer value in it. This constructor 
            still has a link variable which will be set to null. 
            */
            
            value = datum;                                                      // constructor assigns variables
            link = null;                                                        // value to datum and link to null
        }
    }
    
    public void push(int item) {
        /*
        This method is the implementation of the push method in the MyStack 
        interface. This implementation uses the Node class constructor
        to create a new Node, which in this case we have named newNode w
        ith item being the int value variable. It will than link the newNode 
        to the current head than assign the newNode to head. 
        */
        
        Node newNode = new Node(item);                                          // creates Node newNode variable
        newNode.link = head;                                                    // with int value and delinks
        head = newNode;                                                         // current head to allow newNode
                                                                                // to become the head of stack.
    }
    
    public int pop() {
        /*
        This method removes and returns the top (head) element of the stack. 
        If the stack is not empty, it will assign the head element value 
        to int popValue, print out a descritpion of the poped value. Move 
        head down one in the stack, this is done by having head equal the 
        linked head value. (Lowering head after removal.) If stack is empty, 
        it will print a message saying stack is empty and return control 
        back to the user with the menu reprinting. 
        */
        
        if (!isEmpty()) {                                                       // if statement to check for
            int popValue = head.value;                                          // empty stack. If not empty
            System.out.println("The popped value is: " + popValue);              // creates int popValue pointing
            head = head.link;                                                   // to current head. Prints out
            return popValue;                                                    // value, new head is moved down
        }                                                                       // the stack and returns popValue
        System.out.println("The stack is currently empty. No pop done.");       
        return -1;                                                              // If empty, states stack is
    }                                                                           // empty and returns -1
                                                                                
    public int peek() {
        /*
        This is similar to the pop method. In the peek method, we are 
        returning the head element of the stack without removing it. To 
        do this, we first see if the stack is empty, if it isn't, we make 
        an int peekValue at the current head then we print out and return 
        the head element. No linking is done. If the stack is empty, we 
        print a message saying the stack is empty and return control back 
        to the user with the menu to make another selection. 
        */
        
        if (!isEmpty()) {                                                       // if statement to check for
            int peekValue = head.value;                                         // empty stack. If not empty
            System.out.println("The peeked (head) value is: " + peekValue);     // creates int peekValue pointing
            return peekValue;                                                   // to current head. Prints out
        }                                                                       // value, does not remove element,
        System.out.println("The stack is currently empty. No peek done.");      // and returns the peekValue
        return -1;                                                              // If empty, states stack is
    }                                                                           // empty and returns -1
    
    public boolean isEmpty() {
        /*
        This method checks to see if the stack is empty. It does this by 
        returning true if the current top (head) element is null. This would 
        indicate an empty stack. It will be false if head doesn't equal null. 
        This is checked by returning head == null. This method within the 
        MyStack interface helps the operations by checking for an empty stack. 
        */
        
        return head == null;                                                    // states if head == null 
    }                                                                           // then ifEmpty is true
}
