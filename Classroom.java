
//java program for print hello world
public class Main{//class
    public static void main(String args[]){//function
        System.out.print("Hello,everyone my name is Tejas\n");//output print function
       System.out.println("Hello,everyone my name is Tejas");
       System.out.print("Hello,everyone my name is Tejas\n");
}
}

// print -> we write that when syntax 'System.out.print("___");'
// println -> we write that when syntax 'System.out.println("___");'
// "/n" -> we write that when syntax 'system.out.print("__\n);' for use
// everywhere taking a next line

/*
 * Que.1 Print the Pattern
 *
 **
 ***
 ****
 *****
 * 
 * 
 */
public class Main {
    public static void main(String args[]) {
        System.out.println("*");
        System.out.println("**");
        System.out.println("***");
        System.out.println("****");
        System.out.println("*****");
    }

}

/*
 * print the sum and difference , multiply and divisible and modulo between two
 * numbers
 */
public class Main {
    public static void main(String args[]) {
        int a = 10;
        int b = 25;
        int sum = a + b;
        int diff = a - b;
        int multi = a * b;
        int divied = a / b;
        int modulo = a % b;

        System.out.println(sum);
        System.out.println(diff);
        System.out.println(multi);
        System.out.println(divied);
        System.out.println(modulo);
    }
}

import java.util.*;// This is a pakage

public class Main{
    public static void main(String args[]){
        System.out.println("Enter Your name:");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();//we use next for a single word
        String name1 = sc.nextLine();//we will use for print all letter
        //nextInt
        //nextFloat
        //nectLong
        System.out.println(name);
        System.out.println(name1);
    }
}

// Write a java program to take 2 Variables 'a' & 'b' input and print their sum
import java.util.*;

public class Main{
    public static void main(String argu[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println(sum);
    }
}

/*
 * Conditional Statements
 * if,else
 * else if
 * switch
 * break
 */

/*
 * Example of if or else statement writing type is:
 * state 1
 * state 2
 * if(condition){
 * state 3
 * state 4
 * }
 * else{
 * state 5
 * state 6
 * }
 * state 7
 * state 8
 */

import java.util.*;

public class Main{
    public static void  main(String args[]){
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if(age>=18){
            System.out.println("Your can vote or you drive your car!" );
        }else{
            System.out.println("You cannot vote or you must be not drive your car ! ");
        }
        }
    }

// Write a java program to print even and odd numbers
import java.util.*;

public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if(x%2==0){
                System.out.println("Even");
         } else{
                System.out.println("Odd");
         }
        }
    }

// Write a java program to print if a=b so print equal , if a>b so print a is
// greater and if a<b so print a is lesser than b
import java.util.*;

public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a==b){
            System.out.println("a is equal to b");
        }
        else if(a>b){
            System.out.println("a is greater than b");
        }
        else{
            System.out.println("a is lesser than b");
        }
    }
}

// Quiz Karke Dikhao
// If 3 is an even number,print "Bazinga"
public class Main {
    public static void main(String args[]) {
        int x = 3;
        if (x % 2 == 0) {
            System.out.println("Bazinga!");
        } else {
            System.out.println("Wrong is");
        }
    }
}

// Write a java program to print if user enter H or h then print "Namaste ji!",
// if user enter E or e then print "Hello!", if user enter F or f then print
// "Bonjour!" and if user enter any other character then print "Hamba Hamba
// Hamba Mumba Dumba Rumba Fumba!"
import java.util.*;

public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String button = sc.next();
        if(button.equals("H") || button.equals("h")){
            System.out.println("Namaste ji!");
        }
        else if(button.equals("E") || button.equals("e")){
            System.out.println("Hello!");
        }
        else if(button.equals("F") || button.equals("f")){
            System.out.println("Bonjour!");
        }
        else{
            System.out.println("Hamba Hamba Hamba Mumba Dumba Rumba Fumba!");
        }
    }
}

/*
 * switch(variable){
 * case 1: state 1; // we will take here be also characters
 * braek;
 * case 2: state 2;
 * break;
 * case 3: state 3;
 * break;
 * default: state 4;
 * }
 */

// Write a java program to print if user enter 1 then print "Hello!", if user
// enter 2 then print "Namaste!", if user enter 3 then print "Bonjour!" and if
// user enter any other number then print "Hamba Hamba Hamba Rumba Rumba Mumba
// Mumba Dumba!"
import java.util.*;

public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int button = sc.nextInt();
        switch (button) {
            case 1: System.out.println("Hello!");
                break;
            case 2: System.out.println("Namaste!");
                break;
            case 3: System.out.println("Bonjour!");
                break;
            default: System.out.println("Hamba Hamba Hamba Ramba Ramba Mumba Mumba Dumba!");
                break;
        }
    }
}

/*
 * Make a Calculator. Take 2 numbers (a & b) from the user and an operation as
 * follows :
 * 1 : + (Addition) a + b
 * 2 : - (Subtraction) a - b
 * 3 : * (Multiplication) a * b
 * 4 : / (Division) a / b
 * 5 : % (Modulo or remainder) a % b
 * Calculate the result according to the operation given and display it to the
 * user.
 */
import java.util.*;

public class Main{
    public static void main(String args[]){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter two numbers");
        System.out.println("And later enter s for sum, d of difference,m for multiplication ,dv for division and md for modulo");
        int a = sc.nextInt();
        int b = sc.nextInt();
        String button = sc.next(); 
        switch(button){
            case "s": System.out.println(a+b);
                break;
            case "d": System.out.println(a-b);
                break;
            case "m": System.out.println(a*b);
                break;
            case "dv": System.out.println(a/b);
                break;
            case "md": System.out.println(a%b);
                break;
            default: System.out.println("It is Invaild");
                break;

        }
    }
}

/*
 * Ask th user to enter the number of the month & print the name of the
 * month.For ex-
 * For "1" print "january*,"2" print "Fabruary" & so on
 */
import java.util.*;// for input statement that's we will taking here

public class Main{
        public static void main(String args[]){
                System.out.println("Enter j for January ,f for February,m for March,a for April j for Jun,ju for July,au for August,sep for September,oc for Octomber,n for Navember and d for December ");

                Scanner sc = new Scanner(System.in);
                String button = sc.next();
                switch(button){
                        case "j": System.out.println("january");
                                break;
                        case "f": System.out.println("February");
                                break;
                        case "m": System.out.println("March");
                                break;
                        case "a": System.out.println("April");
                                break;
                        case "ma": System.out.println("May");
                                break;
                        case "ju": System.out.println("Jun");
                                break;
                        case "jul": System.out.println("july");
                                break;
                        case "au": System.out.println("August");
                                break;
                        case "sep": System.out.println("September");
                                break;
                        case "oc": System.out.println("Octomber");
                                break;
                        case "n": System.out.println("Navember");
                                break;
                        case "d": System.out.println("December");
                                break;
                        default : System.out.println("Invaild Input");
                }

        }
 }

/*
 * Loops
 * for Loop
 * While Loop
 * do while Loop
 */

/*
 * The syntax of for loop is:-
 * 
 * for(initialization ; condition ; updation) {//Initializing means a starting
 * value of loop and condition means how many times you want to run your loop
 * and updation means how you will update your loop
 * //do something
 * } //here we will taking also a counter variable for counting
 */

// Write a java program to print Hello world for 100 times:
public class Main {
    public static void main(String args[]) {
        for (int counter = 1; counter <= 100; counter++) {
            System.out.println("Hello World!");
        }
    }
}

// Write a java program to print the the numbers from 1 to 10 by using a for
// loop
public class Main {
    public static void main(String args[]) {
        for (int counter = 0; counter < 11; counter++) {// or we replace counter for "i" or "j" also
            // System.out.println(counter);
            System.out.println(counter + "");
        }
    }
}

/*
 * Whlie Loop
 * 
 * while(condition){
 * //do something
 * }
 */
// Write a java program to print the Hello world 10 times by using a while loop
public class Main {
    public static void main(String args[]) {
        int i = 0;
        while (i <= 10) {
            System.out.println("Hello World");
            i++;
        }
    }
}

/*
 * do while Loop
 * 
 * do{
 * //do something
 * }while(condition);
 */

// Write a program to print the numbers form 1 to 100 by using do while loop
public class Main {
    public static void main(String args[]) {
        int i = 0;
        do {
            System.out.println(i);
            i++;

        } while (i <= 10);
    }
}

// if you will take a do while loop that time they will firstly on time print
// your condition by there condition is true or false for example:
public class Main {
    public static void main(String args[]) {
        int i = 12;
        do {
            System.out.println("TRK");
        } while (i < 11);

    }

}

// WAP to print the sum of n natural numbers
import java.util.*;

public class Main{
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                int sum = 0;
                for(int i=1;i<=n;i++){
                     sum+=i;
                }
                        System.out.println(sum);

        }
}

// WAP to print the table of a number input by the user.
import java.util.*;

public class Main{
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                for(int i=1;i<=10;i++){
                        System.out.println(n*i);
                }

        }
}

/*
 * Make a menu driven program. The user can enter 2 numbers, either 1 or 0.
 * If the user enters 1 then keep taking input from the user for a student’s
 * marks(out of 100).
 * If they enter 0 then stop.
 * If he/ she scores :
 * Marks >=90 -> print “This is Good”
 * 89 >= Marks >= 60 -> print “This is also Good”
 * 59 >= Marks >= 0 -> print “This is Good as well”
 * Because marks don’t matter but our effort does.
 * (Hint : use do-while loop but think & understand why)
 * //
 */
import java.util.*;

public class Main{
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                int input;
                int marks;
                do{
                        System.out.println("Enter 1 for continue or 0 for stop:");
                        input = sc.nextInt();
                        if(input==1){//sigle if condition
                                System.out.println("Enter your marks (0 out of 100)");
                                marks = sc.nextInt();
                        if(marks>=90 && marks<=100){//here's created nested if condition
                                System.out.println("This is Good");
                        }else if(marks>=60 && marks<=89){
                                System.out.println("This is also Good");
                        }
                        else if(marks>=0 && marks<=59){
                                System.out.println("This is good as well because maarks is don't matter but our effort does! ");
                        }
                        else{
                                System.out.println("Invalid Marks!");
                        }
                        }
                }while(input != 0);
                System.out.println("Program End");
                        
                }
        }

/*
 * Print the pattern by using nested for loop
 *****
 *****
 *****
 */
/// If one outer loops inside a any (inner) loop which is called nested for loop
public class Main {
    public static void main(String args[]) {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 5; j++) {// outer loop -> It is performs a row operation
                System.out.print("*");// Inner loop -> It is perfroms a column operation
            }
            System.err.println();// We will use for a next line pattern
        }
    }
}

/*
 * Print This pattern
 *****
 * *
 * *
 */
public class Main {
    public static void main(String args[]) {
        int n = 4;
        int m = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {// outer loop -> It is performs a row operation
                if (i == 1 || j == 1 || i == n || j == m) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();// Inner loop -> It is perfroms a column operation
        }
    }
}

/*
 * WAP to print this pattern:
 *
 **
 ***
 */
public class Main {
    public static void main(String args[]) {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

/*
 * Write a Progrm to print this pattern
 ****
 ***
 **
 */
public class Main {
    public static void main(String args[]) {
        for (int i = 4; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

/*
 * WAP to print this pattern
 *
 **
 ***
 ****
 */
public class Main {
    public static void main(String args[]) {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            // inner loop for printing a space
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // inner loop for print star
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

// /*Print the pattern
// 1
// 12
// 123
// 1234
// 12345 */
public class Main {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");// "" for using a space who's covered numbers middle side
            }
            System.err.println();

        }
    }
}

// /*Print the pattern
// 12345
// 1234
// 123
// 12
// 1 */
public class Main {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(j + " ");// "" for using a space who's covered numbers middle side
            }
            System.err.println();

        }
    }
}

// /*Print the pattern
// 1
// 2 3
// 4 5 6
// 7 8 9 10
// 11 12 13 14 15 */
public class Main {
    public static void main(String args[]) {
        int n = 5;
        int num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");// "" for using a space who's covered numbers middle side
                num++;
            }
            System.err.println();

        }
    }
}

/*
 * Print the pattern
 * 1
 * 0 1
 * 1 0 1
 * 0 1 0 1
 * 1 0 1 0 1
 */
public class Main {
    public static void main(String args[]) {
        int n = 5;
        int num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");// "" for using a space who's covered numbers middle side
                num++;
            }
            System.err.println();

        }
    }
}
import java.util.*;// Taking input for permanently statement

public class Main{
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);//Taking input for permanently statement
                        int input;//Because we don't write loop's inner side any initializing or inp
                        int marks;
                do{//Here we are using a while loop because tbey will easily print output when your condition if true or false they don't care about for that
                        System.out.println("Enter 1 for continue and 0 for stop:");
                        input = sc.nextInt();//Here we will taking a input
                        if(input == 1){
                                System.out.println("Enter your marks (0 to out of 100)");
                                marks = sc.nextInt();//here we will taking also be a input for marks
                                if(marks>=90 && marks<=100){
                                        System.out.println("Very Good!");
                                }else if(marks>=80 && marks<=89){
                                        System.out.println("This was also be better!");
                                }else if(marks>=60 && marks<=79){
                                        System.out.println("Make practice to do some better!");
                                }else if(marks>=0 && marks<=59){
                                        System.out.println("Try to make better yourself practical knowladge because marks is not important but your practice is so many important for your future!");
                                }else{
                                        System.out.println("Invalid Marks!");

                                }
                                }
                                }while(input!=0);//It is defined our condition where to where from walk
                                        System.out.println("Program End!");
                                }
                        }
/*
 * Print the pattern
 * *
 ** **
 *** ***
 *********
 *********
 *** ***
 ** **
 * *
 */
import java.util.*;

public class Main{
        public  static void main(String args[]){
                int n = 5;
               // upper half or first part stars
               for(int i=1;i<=n;i++){//Outer loop
                //frist part
                        for(int j=1;j<=i;j++){
                                System.out.print("*");
               }
               //Spaces
                        int spaces = 2*(n-i);
                        for(int k=1;k<=spaces;k++){
                                System.out.print(" ");

               }
               //second part
                        for(int l=1;l<=i;l++){
                                System.out.print("*");
                                }
                        System.out.println();

                        }
                        //Lower or Down half part
                for(int i=n;i>=1;i--){//Outer loop
                //frist part
                        for(int j=1;j<=i;j++){
                                System.out.print("*");
               }
               //Spaces
                        int spaces = 2*(n-i);
                        for(int k=1;k<=spaces;k++){
                                System.out.print(" ");

               }
               //Down or second part stars
                        for(int l=1;l<=i;l++){
                                System.out.print("*");
                                }
                        System.out.println();

                        }

               }

        }

// /*Print the pattern
// *****
// *****
// *****
// *****
// *****
// */
public class Main {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {// outer loop
            // we will take inner loop for spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // stars
            for (int k = 1; k <= 5; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

// /*Print the pattern
// 1
// 2 2
// 3 3 3
// 4 4 4 4
// 5 5 5 5 5 */

public class Main {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {// outer loop
            // we will take inner loop for spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // numbers -> print row numbers row numbers times
            for (int k = 1; k <= i; k++) {
                System.out.print(i + " ");// for using number + space
            }
            System.out.println();
        }
    }
}

// /*Print the pattern
// 1
// 2 1 2
// 3 2 1 2 3
// 4 3 2 1 2 3 4
// 5 4 3 2 1 2 3 4 5 */

public class Main {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {// outer loop
            // we will take inner loop for spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // numbers -> 1st half numbers
            for (int k = i; k >= 1; k--) {
                System.out.print(k + " ");// for using number + space
            }
            // 2nd half numbers
            for (int l = 2; l <= i; l++) {
                System.out.print(l + " ");
            }

            System.out.println();
        }
    }
}

// /*Print the pattern
// *
// * * *
// * * * * *
// * * * * * * *
// * * * * * * *
// * * * * *
// * * *
// * */
public class Main {
    public static void main(String args[]) {
        int n = 4;
        // upper half
        for (int i = 1; i <= n; i++) {
            // for printing spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        // lower half
        for (int i = n - 1; i >= 1; i--) {
            // spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

}

// Write a function to print the sum of two numbers
import java.util.*;

public class Functions{
        public static int calculation(int a ,int  b){//int a and int b is a functions arguments and that is a function's definition
                int sum = a + b;
                return sum;
        }
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                int a = sc.nextInt();
                int b = sc.nextInt();
                int sum = calculation(a,b);//here we are calling a function
                System.out.println("The sum of two numbers is: "+sum);
        }

}

// // Make a function to multiply 2 numbers and return the product
import java.util.*;

public class Functions{
        public static float calculateProduct(float a,float b){
                float multi = a * b;
                return multi;
        }
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                float a = sc.nextFloat();
                float b = sc.nextFloat();
                float multi = calculateProduct(a,b);
                System.out.println("The Product is: "+multi);
        }


 }

// Find the factorial of a numbers.
import java.util.*;

public class Function {
    public static void calculateFactorial(int n) {
        if (n < 0) {
            System.out.println("Invaild Number!");// Because factorial is not a negative number
            return;
        }
        long fact = 1;
        for (int i = n; i >= 1; i--) {
            fact *= i;
        }
        System.out.println(fact);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        calculateFactorial(n);

    }
}

/*
 * Arrays->
 * 
 * Array is
 * a combination if
 * similar data
 * types stored
 * in contingueus
 * memory locatin
 * 
 * Write a
 * java program
 * to print
 * the numbers
 * size and
 * numbers by
 * using in
 * array and
 * their number
 * is giving
 * by the user
 */
.
import java.util.*;

public class Arrays{
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                int size = sc.nextInt();
                int numbers[] = new int[size];
                
                for(int i=0;i<size;i++){//for loop for use a taking input
                        numbers[i] = sc.nextInt();//This statement giving because of taking input of numbers
                }
                for(int i=0;i<size;i++){
                        System.err.println(numbers[i]);
                }

        }

}
// Que. Take an array as input from the user.Search for a given number x and
// print the index at which it occurs.And This position is called linear search
import java.util.*;

public class Arrays{
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                 int size = sc.nextInt();
                int num[] = new int[size];//taking input number size with num array

                for(int i=0;i<size;i++){
                        num[i] = sc.nextInt();//For taking a input of numbers
                }
                int x = sc.nextInt();
                for(int i=0;i<num.length;i++){//here we will  use length because to find x th num's length
                        if(num[i]==x){//here we will checking num arry's value is equal to x or not 
                                System.out.println("x found at index :"+i);
                }
                }

        }
}
// 2-D or two dimentional array
import java.util.*;// This is alsa called java input pacage\

public class Arrays {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int columns = sc.nextInt();
        int[][] num = new int[rows][columns];
        // input
        // rows
        for (int i = 0; i < rows; i++) {
            // column
            for (int j = 0; j < columns; j++) {
                num[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(num[i][j] + " ");
            }
            System.out.println();
        }

    }
}

/*
 * Que.Take a
 * matrix as
 * input from
 * the user.Search for
 * a given
 * number x
 * and print
 * the indices
 * at which
 * it
 * occurs
 */

import java.util.*;// This is alsa called java input pacage

public class Arrays {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int columns = sc.nextInt();
        int[][] num = new int[rows][columns];
        // input
        // rows
        for (int i = 0; i < rows; i++) {
            // column
            for (int j = 0; j < columns; j++) {
                num[i][j] = sc.nextInt();
            }
        }
        int x = sc.nextInt();
        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num.length; j++) {
                if (num[i][j] == x) {
                    System.out.print("Found x at location(" + i + "," + j + ")");
                }
            }

        }
    }
}
// WAP to take inpt from the user and print their name
import java.util.*;

public class Strings {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println("Your name is: " + name);
    }
}

WAP to
explain the
concetination of
sting
import java.util.*;

public class Strings{
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                        String firstname = sc.next();
                        String lastname = sc.next();
                        System.out.println("Your name is: "+firstname+" "+lastname);
                        //If you want to print any strings length that method is
                        System.out.println("Length of your name is:"+(firstname+lastname).length());
                        //If you want to print your full name that's method is charAt
                        for(int i=0;i<(firstname+lastname).length();i++){
                                System.err.println((firstname+lastname).charAt(i));
                        //If you want to compare your string that's method is
                        //1 st case for checking str1 > str2 it's return +ve value
                        //2 nd case for checking str1 == str2 it's return 0
                        //3 rd case for checking str1 < str2 it's return -ve value for example hello & wello
                        if(firstname.compareTo(lastname)==0){
                                System.out.println("Strings are equal!");
                        }else{
                                System.out.println("Strings are not equal!");
                        }

                        }
                        }
        }

Sub String
import java.util.*;

public class Strings{
        public static void main(String args[]){
                 String sentence = "My name is Tejas!";
                 String name = sentence.substring(11,sentence.length());//for using 11 idx to last idx
                 System.out.println(name);

        }
}
// How to build a string builder
import java.util.*;

public class Strings {
    public static void main(String args[]) {
        StringBuilder sb = new StringBuilder("Tejas");
        System.out.println(sb);

        // Char at inedx 0
        System.out.println(sb.charAt(0));// That is print sub str 0th index char

        // Set char at index 0
        sb.setCharAt(0, 'F');// That is change sub str first char or replace it that
        System.out.println(sb);
        // If you want to inseting S on your sub str 0th index that's method is
        sb.insert(0, "S");// This 0 is 0th inddx and S is your inserting condition
        System.out.println(sb);
        // If you want to delete your sub str any char that's method is
        // detele the extra index
        sb.delete(2, 4);
        System.out.println(sb);
        // If you want to add your sub str end any index's that method is:
        sb.append("TRK");
        System.out.println(sb);// and string add condition is str = str + "e"
        // If you want to print any sub str length that's method is:
        System.out.println(sb.length());
        // If you want to print any sub str char in reverse order that's method is:
        for (int i = 0; i < sb.length() / 2; i++) {// n/2 is a constant but that's place originally is O(n)
            int front = i;
            int back = sb.length() - 1 - i;// 5th possition -1 th - 0 th => 4

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);
            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);
        }
        System.out.println(sb);

    }

}

/*
 * Section Sorting
 * in java
 * programming
 * language
 */
import java.util.*;

class Sorting{
        public static void print(int arr[]){
                for(int i = 0;i<arr.length;i++){
                        System.out.println(arr[i]+" ");
                }
        }
        public static void main(String args[]){
                int arr[] = {7,8,3,2,1};
                //Boubble Sort
                for(int i=0;i<arr.length-1;i++){//n-1 because we will compare with next element that's why we will take n-1
                        for(int j = 0;j<arr.length-i-1;j++){//n-i-1 because we will compare with next element that's why we will take n-i-1
                                if(arr[j]>arr[j+1]){//Here we will compare with next element that's why we will take j+1
                                        //Swap
                                        int swap = arr[j];
                                        arr[j] = arr[j+1];
                                        arr[j+1] = swap;
                                }
                        }
                }
                print(arr);
        }

}
// Selection Sort
import java.util.*;

class SelectionSort{
        public static void print(int arr[]){
                for(int i = 0;i<arr.length;i++){
                        System.out.println(arr[i]+" ");
                }
        }
        public static void main(String args[]){
                int arr[] = {7,8,3,2,1};
                //Selection Sort
                for(int i=0;i<arr.length-1;i++){//n-1 because we will compare with next element that's why we will take n-1
                        int minIndex = i;//Here we will take a minIndex variable for comparing with next element
                        for(int j = i+1;j<arr.length;j++){//n-i-1 because we will compare with next element that's why we will take n-i-1
                                if(arr[minIndex]>arr[j]){//Here we will compare with next element that's why we will take j+1
                                        minIndex = j;//Here we will change the minIndex value for comparing with next element
                                }
                        }
                        //Swap
                        int swap = arr[minIndex];
                        arr[minIndex] = arr[i];
                        arr[i] = swap;
                }
                print(arr);
        }
}// Here Time complexity is O(n^2) because we will compare with next element
 // that's why we will take n-1 and n-i-1 and space complexity is O(1) because we
 // will not take any extra space for sorting that's why we will take constant
 // space.

// Insertion Sort
import java.util.*;

class InsertionSort{
        public static void print(int arr[]){
                for(int i = 0;i<arr.length;i++){
                        System.out.println(arr[i]+" ");
                }
        }
        public static void main(String args[]){
                int arr[] = {7,8,3,2,1};
                //Insertion Sort
                for(int i=1;i<arr.length;i++){//Here we will start from 1 because we will compare with previous element that's why we will take i-1
                        int current = arr[i];//Here we will take a current variable for comparing with previous element
                        int j = i-1;//Here we will take a j variable for comparing with previous element
                        while(j>=0 && arr[j]>current){//Here we will compare with previous element that's why we will take j-1 and current because we will compare with current element
                                arr[j+1] = arr[j];//Here we will change the value of j+1 because we will compare with current element that's why we will take j+1
                                j--;//Here we will decrease the value of j because we will compare with previous element that's why we will take j-1
                        }
                        arr[j+1] = current;//Here we will change the value of j+1 because we will compare with current element that's why we will take j+1
                }
                print(arr);
        }
}// Here Time complexity is O(n^2) because in worst case when array is sorted in
 // reverse order that's why we will take n-1 and space complexity is O(1)
 // because we will not take any extra space for sorting that's why we will take
 // constant space.

// Recursion in java programming languege
// prerequisites
// 1. Iteration
// 2. Functions
// It is a similar of iteration
// Many sorting algorithms are based on recursion
// Tress and Graphs are so many advanced data structures which are based on
// recursion.
// Recusion :- When a fuction calls itself it is called recursion and the
// function is called recursive function.
// Outer fuction is always think that the inner function do all the work are
// properly done and the outer funtion do some work and taking the steps

// print the numbers from 5 to 1 by using recursion
import java.util.*;

public class Recursion {
        public static void printNum(int n){//void we use because we will not return any value that's why we will take void
                if(n==0){
                        return;//Base case
                }
                System.out.println(n);//Here we will print the number before calling the function because we will print in decreasing order that's why we will take n before calling the function
                printNum(n-1);//Here we will call the function for decreasing the number that's why we will take n-1
        }

        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                printNum(n);
        }
}// If we will creating a recursive function then if we will call that many many
 // time that's time they will creating a many many time's of a memory space.
 // If we don't taking any base case in our recursive function then our memory's
 // inside's happening a Stack Overflow.

// Write a recursive function to print the numbers from 1 to n
import java.util.*;

public class Recursion{
        public static void printNum(int m){
                if(m==0){
                        return;//Base case
                }
                printNum(m-1);//Here we will call the function for increasing the number that's why we will take n+1
                System.out.println(m);//Here we will print the number after calling the function because we will print in increasing order that's why we will take n after calling the function
        }
        public static void main(String args[]){
                int n = 1;
                Scanner sc = new Scanner(System.in);
                int m = sc.nextInt();
                printNum(m);
        }
}
// Write a recursive function to print the sum of first n natural numbers
import java.util.*;

public class Recursion{
        public static void calculateSum(int i, int n, int sum){
                if(i==n){
                 sum+=i;
                 System.out.println(sum);//for counting and print the ittaration
                 return;//Base case
                }
                sum+=i;
                calculateSum(i+1, n, sum);
                System.out.println(i);
        }
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                calculateSum(1, n, 0);
        }
}
// Print the factorial of a number by using recursion
import java.util.*;

public class Recursion {
    public static int calculateFactorial(int n) {
        if (n == 0 || n == 1) {
            return 1;// Base case
        }
        return n * calculateFactorial(n - 1);// Here we will call the function for decreasing the number that's why we
                                             // will take n-1
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fact = calculateFactorial(n);
        System.out.println(fact);
    }
}

/*
 * Write a
 * recursive function
 * to print
 * the Fibonacci
 * series up
 * to n terms
 */
.
import java.util.*;

public class Recursion {
    public static void printFibonacci(int n, int a, int b) {
        if (n == 0) {
            return;// Base case
        }
        System.out.println(a);// Here we will print the number before calling the function because we will
                              // print in increasing order that's why we will take n before calling the
                              // function
        printFibonacci(n - 1, b, a + b);// Here we will call the function for increasing the number that's why we will
                                        // take n-1 and b and a+b because we will compare with current element
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printFibonacci(n, 0, 1);
    }
}

or we
will write that this code
for
import java.util.*;

public class Recursion {
    public static void printFibonacci(int a, int b, int n) {
        if (n == 0) {
            return;
        }
        int c = a + b;
        System.out.println(c);
        printFibonacci(b, c, n - 1);

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0, b = 1;
        System.out.println(a);
        System.out.println(b);
        printFibonacci(a, b, n - 2);
    }
}

/*
 * Stacks number of function's
 * or levels
 * are be
 * called.This height
 * is called
 * the Stack height
 * 
 * // Print x^n (stack height is n)
 */
import java.util.*;

public class Recursion{
        public static int calcPower(int x,int n){
                if(n==0){
                        return 1;//Base case1
                }
                if(x==0){
                        return 0;//Base case2
                }
                int power = calcPower(x, n-1);//work
                return x*power;//Here we will call the function for increasing the number that's why we will take n-1
                }
                public static void main(String args[]){
                        int x =2,n = 5;
                        int result = calcPower(x, n);
                        System.out.println(result);

                }
        }

// WAF to print the x^n (stack height = log n)
import java.util.*;

public class Recursion{
        public static int calcPower(int x,int n){
                if(n==0){
                        return 1;//Base case1
                }
                if(x==0){
                        return 0;//Base case2
                }
                //if n is even
                if(n%2==0){
                        return calcPower(x,n/2)*calcPower(x,n/2);
                }else{
                        return x*calcPower(x,n/2)*calcPower(x,n/2);
                }
                }
        public static void main(String args[]){
                int x =2,n = 5;
                int result = calcPower(x, n);
                System.out.println(result);

        }
}
// WAF to print & Solve The Tower of Hanoi problem
import java.util.*;

public class Recursion {
    public static void towerOfHanoi(int n, String source, String helper, String destination) {
        if (n == 0) {
            return;// Base case
        }
        // Move n-1 disks from source to helper using destination as a helper
        towerOfHanoi(n - 1, source, destination, helper);
        // Move the nth disk from source to destination
        System.out.println("Move disk " + n + " from " + source + " to " + destination);
        // Move n-1 disks from helper to destination using source as a helper
        towerOfHanoi(n - 1, helper, source, destination);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        towerOfHanoi(n, "S", "H", "D");
    }
}

/*
 * Print a
 * string in
 * reverse order
 * using
 * recursion
 * import java.util.*;
 */

public class Recursion {
    public static void printRev(String str, int idx) {
        if (idx == 0) {
            System.out.println(str.charAt(idx));
            return;// Base case
        }
        System.out.println(str.charAt(idx));
        printRev(str, idx - 1);// Here we will call the function for decreasing the index that's why we will
                               // take idx-1
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        printRev(str, str.length() - 1);// For using a reverse order
    }

}

// Que. WAF to find the first & last accourece of an elements in an string
import java.util.*;

public class Recursion{
        public static int first = -1;  //We will take first variable for because if we will give a static value of our program then our value is fix in our stack.
        public static int last = -1;
        public static void findOccurence(String str,int idx,int element){
                if(idx==str.length()){
                        System.out.println(first);
                        System.out.println(last);
                        return;
                }
                char currentChar = str.charAt(idx);
                if(currentChar == element){
                        if(first==-1){
                                first = idx;
                        }else{
                                last = idx;
                        }
                }
                findOccurence(str, idx+1, element);//Here we will call the function for increasing the index that's why we will take idx+1
        }

        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                String str = sc.nextLine();
                char element = sc.next().charAt(0);
                findOccurence(str, 0, element);  

        }
}

// Write a function to check if an array is sorted (Strictly increasing order)
import java.util.*;

public class Recursion {
    public static boolean isSorted(int arr[], int idx) {
        if (arr.length == 0 || idx == arr.length - 1) {
            return true;
        }
        if (arr[idx] > arr[idx + 1]) {
            return false;
        }
        return isSorted(arr, idx + 1);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int arr[] = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        boolean result = isSorted(arr, 0);
        System.out.print(result);
    }
}

/*
 * Move all"x"
 * to end
 * of the
 * string.Where idx
 * means index.
 * Time complexity
 * 
 * is O(n) because we will traverse the string once that's why we will take n
 * and space complexity
 * 
 * is O(n+count) that reason O(2n) or then O(n) because we will take a new
 * string for storing the result that's why we will take n. For example if we
 * will give "axbcxxd" then our output is
 * "axbcxxd"
 */
import java.util.*;

public class Recursion {
    public static void maveAllX(String str, int idx, int count, String newStr) {
        if (idx == str.length()) {
            for (int i = 0; i < count; i++) {
                newStr += 'x';
            }
            System.out.println(newStr);
            return;
        }
        char currentChar = str.charAt(idx);
        if (currentChar == 'x') {
            count++;
            maveAllX(str, idx + 1, count, newStr);
        } else {
            newStr += currentChar;
            maveAllX(str, idx + 1, count, newStr);
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        maveAllX(str, 0, 0, "");
    }
}

Que.Remove duplicates
in a
string using
recursion
import java.util.*;

public class Recursion{
    public static boolean[] map = new boolean[26];//Here we will take a boolean array for storing the value of our string because we will check the value of our string is already present or not that's why we will take a boolean array and 26 because we will check the value of our string is already present or not that's why we will take 26 for storing the value of our string.
        public static void removeDuplicates(String str,int idx,String newStr){
                if(idx==str.length()){
                        System.out.println(newStr);
                        return;
                }
                char currentChar = str.charAt(idx);
                if(map[currentChar-'a']==true){//Here we will check the value of our string is already present or not that's why we will take currentChar-'a' because we will check the value of our string is already present or not that's why we will take currentChar-'a' for storing the value of our string.
                        removeDuplicates(str, idx+1, newStr);
                        newStr+=currentChar;
                }else{
                    newStr+=currentChar;
                    map[currentChar-'a'] = true;//Here we will check the value of our string is already present or not that's why we will take currentChar-'a' because we will check the value of our string is already present or not that's why we will take currentChar-'a' for storing the value of our string.
                    removeDuplicates(str, idx+1, newStr);
                }
                removeDuplicates(str, idx+1, newStr);
        }
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                String str = sc.nextLine();
                removeDuplicates(str, 0, "");
        }
}

// Que Print all the subsequemces of a string using recursion.
import java.util.*;

public class Recursion{
    public static void printSubsequences(String str, int idx, String newStr) {
        if (idx == str.length()) {
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(idx);
        //Yes Choice
        printSubsequences(str, idx + 1, newStr + currChar);
        //No Choice
        printSubsequences(str, idx + 1, newStr);
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        printSubsequences(str, 0, "");
    }


}// Time complexity is O(2^n) because we will traverse the string twice for each
 // character that's why we will take 2^n and space complexity is O(n) because we
 // will take a new string for storing the result that's why we will take n. For
 // example if we will give "abc" then our output is

// Print all the unique subsequences of a string using recursion.
import java.util.HashSet;
import java.util.*;

public class Recursion{
        public static HashSet<String> set = new HashSet<>();//Here we will take a hashset for storing the value of our string because we will check the value of our string is already present or not that's why we will take a hashset for storing the value of our string.
        public static void printUniqueSubsequences(String str, int idx, String newStr, HashSet<String> set) {
            if (idx == str.length()) {
                if (set.contains(newStr)) {
                    return;
                } else {
                    System.out.println(newStr);
                    set.add(newStr);
                    return;
                }
            }
            char currChar = str.charAt(idx);
            //Yes Choice
            printUniqueSubsequences(str, idx + 1, newStr + currChar, set);
            //No Choice
            printUniqueSubsequences(str, idx + 1, newStr, set);
        }
        public static void main(String args[]) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            printUniqueSubsequences(str, 0, "", set);
        }
    }// Time complexity is O(2^n) because we will traverse the string twice for each
// character that's why we will take 2^n and space complexity is O(n) because we
// will take a new string for storing the result that's why we will take n. For
// example if we will give "aaa" then our output is

/*
 * print the nokia phone keypad pattern by using recursion and also be using a
 * for Loop.
 * where
 * 0 -> .
 * 1 -> "abc"
 * 2 -> "def"
 * 3 -> "ghi"
 * 4 -> "jkl"
 * 5 -> "mno"
 * 6 -> "pqrs"
 * 7 -> "tu"
 * 8 -> "vwx"
 * 9 -> "yz"
 */

import java.util.*;

public class Recursion {
    public static String[] keypad = { ".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz" };// Here we
                                                                                                          // will take a
                                                                                                          // string
                                                                                                          // array
                                                                                                          // because
                                                                                                          // storing our
                                                                                                          // value for
                                                                                                          // fixing
                                                                                                          // position.

    public static void printKPC(String str, int idx, String newStr) {
        if (idx == str.length()) {
            System.out.println(newStr);// new str means a combination of our string that's why we will take new str for
                                       // storing the result.
            return;
        }
        char currChar = str.charAt(idx);
        String Mapping = keypad[currChar - '0'];
        for (int i = 0; i < Mapping.length(); i++) {
            char currCode = Mapping.charAt(i);
            printKPC(str, idx + 1, newStr + currCode);
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        printKPC(str, 0, "");
    }
}

Print all
the permutations
of a
string using
recursion and for loop
.
import java.util.*;

public class Recursion {
    public static void printPermutations(String str, String newStr) {// here new str means a permutation of a str.
        if (str.length() == 0) {
            System.out.println(newStr);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char currChar = str.charAt(i);
            String newString = str.substring(0, i) + str.substring(i + 1);
            printPermutations(newString, newStr + currChar);
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        printPermutations(str, "");
    }
}

Count total
paths in
a maze
to move

from (0,0) to (n,m) where n=3,m=4.
import java.util.*;

public class Recursion{ 
        public static int countPaths(int i, int j, int n, int m){
                if(i==n || j==m){
                        return 0;//Base case1
                }
                if(i==n-1 && j==m-1){
                        return 1;//Base case2
                }
                //Right
                int right = countPaths(i, j+1, n, m);
                //Down
                int down = countPaths(i+1, j, n, m);
                return right + down;
        }
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                int m = sc.nextInt();
                int totalPaths = countPaths(0, 0, n, m);
                System.out.println(totalPaths);
        }
}

// place tiles of size 1*m of size n*m floor.
import java.util.*;

public class Recursion {
    public static int placeTiles(int n, int m) {
        if (n == m) {
            return 2;// Base case1
        }
        if (n < m) {
            return 1;// Base case2
        }
        // Vertical
        int vertical = placeTiles(n - m, m);
        // Horizontal
        int horizontal = placeTiles(n - 1, m);
        return vertical + horizontal;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int totalWays = placeTiles(n, m);
        System.out.println(totalWays);
    }
}

Find the
number of
ways in
which you
can ivite
n people
to your party,
single or
in pairs
,
import java.util.*;

public class Recursion {
    public static int countInvite(int n) {
        if (n == 0 || n == 1) {
            return 1;// Base case
        }
        // Single
        int single = countInvite(n - 1);
        // Pair
        int pair = (n - 1) * countInvite(n - 2);
        return single + pair;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int totalWays = countInvite(n);
        System.out.println(totalWays);
    }
}

// Print all the subsets of set first n natural numbers.
import java.util.*;

public class Recursion {
    public static void printSubsets(int n, ArrayList<Integer> subset) {
        for (int i = 0; i < subset.size(); i++) {
            System.out.print(subset.get(i) + " ");
        }
        System.out.println();
    }

    public static void findSubsets(int n, ArrayList<Integer> subset) {
        if (n == 0) {
            printSubsets(n, subset);
            return;
        }
        // Yes Choice
        subset.add(n);
        findSubsets(n - 1, subset);
        // No Choice
        subset.remove(subset.size() - 1);
        findSubsets(n - 1, subset);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        findSubsets(n, new ArrayList<>());
    }
}

// print the example of backtracking by using recursion and for loop.

import java.util.*;

public class Recursion {
    public static void printPermutation(String str, String Permutation, int idx) {
        if (str.length() == 0) {
            System.out.println(Permutation);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char currChar = str.charAt(i);
            String newString = str.substring(0, i) + str.substring(i + 1);
            printPermutation(newString, Permutation + currChar, idx + 1);
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        printPermutation(str, "", 0);// Time complexity is O(n*n!) because we will traverse the string n! times for
                                     // each character that's why we will take n! and space complexity is O(n)
                                     // because we will take a new string for storing the result that's why we will
                                     // take n. For example if we will give "abc" then our output is
    }
}

print all
solutions where
queen are
safe in
a chess
board of
size n*n
.
import java.util.*;

public class Recursion {

    public void helper(char[][] board, List<List<String>> allBoard, int col) {// Time complexity of this question is
                                                                              // O(n^n)
        if (col == board.length) {
            allBoard.add(construct(board));
            return;
        }

        for (int row = 0; row < board.length; row++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 'Q';
                helper(board, allBoard, col + 1);
                board[row][col] = '.'; // backtrack
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> allBoard = new ArrayList<>();
        char[][] board = new char[n][n];

        // Initialize board
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        helper(board, allBoard, 0);
        return allBoard;
    }

    public boolean isSafe(char[][] board, int row, int col) {

        // upper diagonal
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q')
                return false;
        }

        // left side
        for (int j = col; j >= 0; j--) {
            if (board[row][j] == 'Q')
                return false;
        }

        // lower diagonal
        for (int i = row, j = col; i < board.length && j >= 0; i++, j--) {
            if (board[i][j] == 'Q')
                return false;
        }

        return true;
    }

    public List<String> construct(char[][] board) {
        List<String> res = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            res.add(new String(board[i]));
        }
        return res;
    }

    // // MAIN METHOD TO PRINT OUTPUT
    public static void main(String[] args) {
        Recursion obj = new Recursion();
        int n = 4; // You can change n

        List<List<String>> solutions = obj.solveNQueens(n);

        System.out.println("Total Solutions: " + solutions.size());

        for (List<String> board : solutions) {
            for (String row : board) {
                System.out.println(row);
            }
            System.out.println();
        }
    }
}

// Write a function to solve the Sudoku puzzle using backtracking and recursion.
import java.util.*;

public class Recursion {

    // Check if placing num is safe
    public boolean isSafe(int[][] board, int row, int col, int num) {

        // Check row & column
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == num || board[i][col] == num) {
                return false;
            }
        }

        // Check 3x3 grid
        int startRow = (row / 3) * 3;// parenthesis use for clarity.
        int startCol = (col / 3) * 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j] == num) {
                    return false;
                }
            }
        }

        return true;
    }

    // Solve Sudoku using recursion + backtracking
    public boolean solveSudoku(int[][] board) {

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {

                // Empty cell
                if (board[row][col] == 0) {

                    // Try numbers 1–9
                    for (int num = 1; num <= 9; num++) {

                        if (isSafe(board, row, col, num)) {
                            board[row][col] = num; // place

                            if (solveSudoku(board)) {
                                return true;
                            }

                            board[row][col] = 0; // backtrack
                        }
                    }

                    return false; // no valid number
                }
            }
        }

        return true; // solved
    }

    // Print board
    public static void printBoard(int[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Recursion obj = new Recursion();

        int[][] board = {
                { 5, 3, 0, 0, 7, 0, 0, 0, 0 },
                { 6, 0, 0, 1, 9, 5, 0, 0, 0 },
                { 0, 9, 8, 0, 0, 0, 0, 6, 0 },
                { 8, 0, 0, 0, 6, 0, 0, 0, 3 },
                { 4, 0, 0, 8, 0, 3, 0, 0, 1 },
                { 7, 0, 0, 0, 2, 0, 0, 0, 6 },
                { 0, 6, 0, 0, 0, 0, 2, 8, 0 },
                { 0, 0, 0, 4, 1, 9, 0, 0, 5 },
                { 0, 0, 0, 0, 8, 0, 0, 7, 9 }
        };

        if (obj.solveSudoku(board)) {
            printBoard(board);
        } else {
            System.out.println("No solution exists.");
        }
    }
}

// //Explain OOPS concept
// //Clsses and Objects
// //For example maroti 800 car is an object and and thats blue print is a class
// because it is a blueprint of our object and we will create many objects from
// our class that's why we will take class for creating a blueprint of our
// object.
import java.util.*;

class Pen {
    String colour;
    String type;// bollpoint or jel pen

    public void write() {
        System.out.println("Writing something");
    }

    public void printColour() {
        System.out.println(this.colour);
    }

}

class Student {
    String name;
    int age;

    public void printInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }

    Student(String name, int age) {// Constructor
        System.out.println("Constructor is called");
        this.name = name;// Here we will use this keyword for because we will use the same name for our
                         // parameter and our instance variable that's why we will take this keyword for
                         // differentiating the value of our parameter and our instance variable.
        this.age = age;// Here this.age is a object's age and age is a parameter.
    }

    Student(Student s2) {
        this.name = s2.name;
        this.age = s2.age;
    }

    Student() {

    }
}

public class OOPS {// OOPS means Object Oriented Programming System. It is a programming paradigm
                   // that uses objects and classes to design and structure software. It is based
                   // on the concept of "objects", which can contain data and code that manipulates
                   // that data. The main principles of OOPS are Encapsulation, Inheritance,
                   // Polymorphism, and Abstraction.
    public static void main(String[] args) {
        Student s1 = new Student();// Here new is a keyword and the student() is a constructor function.Constructor
                                   // is a special function that is used to initialize the object and it is called
                                   // when the object is created that's why we will take constructor for
                                   // initializing the object and new is a keyword that is used to create an object
                                   // that's why we will take new for creating an object.
        s1.name = "Tejas Khodankar";
        s1.age = 18;
        Student s2 = new Student(s1);
        s2.printInfo();
        Pen pen1 = new Pen();
        pen1.colour = "Blue";
        pen1.type = "Ballpoint";
        Pen pen2 = new Pen();
        pen2.colour = "Black";
        pen2.type = "Gel";
        pen1.write();
        pen1.printColour();
        pen2.write();
        pen2.printColour();
        System.out.println(pen1.type);
        System.out.println(pen2.type);

    }
}
// //Classes and objects are also be called data and members.

// Polymorphism
// Polymorphism means many forms. It is a feature of OOPS that allows objects of
// different classes to be treated as objects of a common superclass. It is
// achieved through method overriding and method overloading. Method overriding
// is when a subclass provides a specific implementation of a method that is
// already defined in its superclass. Method overloading is when a class has
// multiple methods with the same name but different parameters. Polymorphism
// allows for code reusability and flexibility in programming.
// Complie time polymorphism is also be called method overloading and runtime
// polymorphism is also be called method overriding.
import java.util.*;

class Student {
    String name;
    int age;

    public void printInfo(String name) {// If that fuction's return type is not same then their then it is not a method
                                        // overloading because in method overloading their return type is same but their
                                        // parameter is different that's why we will take parameter for method
                                        // overloading.
        System.out.println("Name: " + this.name);// But if their return type is same then it is a method overloading
                                                 // because in method overloading their return type is same but their
                                                 // parameter is different that's why we will take argument for method
                                                 // overloading.
    }

    public void printInfo(int age) {// Constructor
        System.out.println("Age: " + this.age);
    }

    public void printInfo(String name, int age) {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

public class OOPS {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Tejas Khodankar";
        s1.age = 18;
        s1.printInfo(s1.name);
        s1.printInfo(s1.age);
        s1.printInfo(s1.name, s1.age);
    }
}

// Inheritence

/*
 * Inheritance is
 * a fundamental
 * principle of
 * OOPS that
 * allows a new class(
 * called a
 * subclass
 * or
 * import java.util.*;
 */

class Shape {
    public void area() {
        System.out.println("Displaying the area of the Shape");
    }
}

class Triangle extends Shape {// Type of inheritance is single inheritance because we will inherit the
                              // properties of one class to another class that's why we will take single
                              // inheritance.
    public void area(int base, int height) {
        System.out.println("Area of Triangle: " + ((1 / 2.0) * base * height));
    }
}

class EqualateralTriangle extends Triangle {// Type of inheritance is multilevel inheritance because we will inherit the
                                            // properties of one class to another class and then we will inherit the
                                            // properties of that class to another class that's why we will take
                                            // multilevel inheritance.
    public void area(int base, int height) {
        System.out.println("Area of Equilateral Triangle: " + ((Math.sqrt(3) / 4) * base * height));
    }
}

class Circle extends Shape {// Type of inheritance is hierarchical inheritance because we will inherit the
                            // properties of one class to multiple classes that's why we will take
                            // hierarchical inheritance.
    public void area(int radius) {
        System.out.println("Area of Circle: " + (Math.PI * radius * radius));
    }
}

public class OOPS {
    public static void main(String[] args) {
        Triangle t1 = new Triangle();
        t1.area(5, 10);
        EqualateralTriangle et1 = new EqualateralTriangle();
        et1.area(5, 10);
        Circle c1 = new Circle();
        c1.area(7);
    }
}

// Pakages
// A package is a namespace that organizes a set of related classes and
// interfaces. It is used to avoid name conflicts and to control access to
// classes and interfaces. A package can be imported using the import keyword.
// For example, if we want to use the Scanner class from the java.util package,
// we can import it using the following statement:
// It is mainly two types of packages are there in java.(1)Built-in packages
// (2)User-defined packages. Built-in packages are those packages that are
// already defined in java and we can use them directly without creating them.
// For example, java.util, java.io, java.lang etc. User-defined packages are
// those packages that we create by ourselves for organizing our classes and
// interfaces. For example, if we want to create a package named "com.example"
// then we can create a package using the following statement:

// Bit Manipulation
// Bit manipulation is a technique used to perform operations on individual bits
// of data. It is often used in low-level programming and can be more efficient
// than using higher-level data structures. Common bit manipulation operations
// include bitwise AND, OR, XOR, NOT, left shift, and right shift. These
// operations can be used to set, clear, toggle, or check the value of specific
// bits in a binary representation of data.
// Que Get the 3 rd bit of a number n. For example if n=5 and bit mask : 1<<i
// and operation is and.
import java.util.*;

public class Bits {
    public static void main(String args[]) {
        int n = 5;
        int pos = 2;
        int bitMask = 1 << pos;

        if ((bitMask & n) == 0) {
            System.out.println("Bit was zero");
        } else {
            System.out.println("Bit was one");

        }

    }
}

// Set the 2nd bit (position = 1) of a number n. For example if n=5 and bit mask
// : 1<<i and operation is or.
import java.util.*;

public class Bits {
    public static void main(String args[]) {
        int n = 5;
        int pos = 1;
        int bitMask = 1 << pos;
        int newNumber = bitMask | n;
        System.out.println(newNumber);

    }
}

// Clear the 3rd bit position = 2) of a number n. For example if n=5 and bit
// mask : (1<<i) and operation is and with not.

import java.util.*;

public class Bits {
    public static void main(String args[]) {
        int n = 5;
        int pos = 2;
        int bitMask = ~(1 << pos);
        int newNumber = bitMask & n;
        System.out.println(newNumber);

    }
}

// IF you want to display binary bits in your output so then you will make there
// a different function.

// Update Bit the 2nd bit (position = 1) of a number n =5 and there for set bit
// operation is 1<<1 and their or and for clear bit operation is 1<<2 and their
// and with not.

import java.util.*;

public class Bits {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int oper = sc.nextInt();
        // oper = 1 :set oper = 0 : clear
        int n = 5;// 0101 -> 0111 -> decimal 7
        int pos = 1;
        int bitMask = 1 << pos;
        if (oper == 1) {
            // Set
            int newNumber = bitMask | n;
            System.out.println(newNumber);
        } else {
            // Clear
            bitMask = ~(1 << pos);
            int newNumber = bitMask & n;
            System.out.println(newNumber);
        }
    }
}

Write a
program to find if
a number
is a
power of 2
or not
.
import java.util.*;

public class Bits {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if ((n & (n - 1)) == 0) {
            System.out.println("Power of 2");
        } else {
            System.out.println("Not a power of 2");
        }
    }
}

// Write a program to toggle a bit a position = “pos” in a number “n”.
import java.util.*;

public class Bits {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int pos = sc.nextInt();
        int bitMask = 1 << pos;
        int newNumber = bitMask ^ n;
        System.out.println(newNumber);
    }
}

// Write a program to count the number of 1’s in a binary representation of the
// number.
import java.util.*;

public class Bits {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        while (0 < n) {
            if ((n & 1) == 1) {
                count++;
            }
            n = n >> 1;// here we will right shift the number because we will check the last bit of the
                       // number that's why we will take n>>1 for right shifting the number.
        }
        System.out.println(count);
    }
}

// Write 2 functions => decimalToBinary() & binaryToDecimal() to convert a
// number from one number system to another. [BONUS]
import java.util.*;

public class Bits {
    public static String decimalToBinary(int n) {
        StringBuilder binary = new StringBuilder();
        while (0 < n) {
            binary.insert(0, n & 1);
            n = n >> 1;
        }
        return binary.toString();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String binary = decimalToBinary(n);
        System.out.println("Binary representation: " + binary);
    }
}

// String Builder
// String Builder is a mutable sequence of characters. It is used to create and
// manipulate strings in Java. String Builder is more efficient than String when
// we need to perform multiple string concatenations because it does not create
// a new object every time we concatenate a string. String Builder has various
// methods like append(), insert(), delete(), reverse() etc. that can be used to
// manipulate the string. For example, if we want to concatenate two strings
// "Hello" and "World" using String Builder, we can do it as follows:
// But String is immutable thats reson we will used string buiulder in java

// Sorting in java languege
// Sorting is the process of arranging data in a specific order. In Java, there
// are several sorting algorithms available, such as Bubble Sort, Selection
// Sort, Insertion Sort, Merge Sort, Quick Sort, etc. Each algorithm has its own
// time complexity and space complexity. For example, Bubble Sort has a time
// complexity of O(n^2) and space complexity of O(1), while Merge Sort has a
// time complexity of O(n log n) and space complexity of O(n). Java also
// provides built-in sorting methods like Arrays.sort() and Collections.sort()
// that can be used to sort arrays and collections respectively.
// Bubble sort
import java.util.*;

public class Sorting {
    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int arr[] = { 7, 8, 3, 1, 2 };
        // Bubble Sort
        for (int i = 0; i < arr.length - 1; i++) {// O(n)
            for (int j = 0; j < arr.length - i - 1; j++) {// It's do swaping works.O(n)
                // Swap
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        printArray(arr);// Function calling.
    }// Time complexity of the bubble sort is O(n^2).
}

Selection Sorting
is a
index based
sorting where
we will
capare with
smallest element
to any
further element
.
import java.util.*;

public class Sorting {
    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int arr[] = { 7, 8, 2, 1, 3 };
        // Selection Sort
        for (int i = 0; i < arr.length - 1; i++) {
            int smallest = i;// Here we will storing our smallest element in index.
            for (int j = i + 1; j < arr.length; j++) {// here swaping works.
                if (arr[smallest] > arr[j]) {
                    int temp = arr[smallest];
                    arr[smallest] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        printArray(arr);// Function calling.

    }// Here the time complexity is also O(n^2).
}

// Insertion Sorting means we will take here first a sorted and unsorted part
// then we will campare that element with the any different element and we will
// do sorted there whenever our array is not made a sorted array.
import java.util.*;

public class Sorting {
    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int arr[] = { 7, 8, 3, 1, 2 };

        // Insertion Sorting
        for (int i = 1; i < arr.length; i++) {
            int current = arr[i];
            int j = i - 1;
            while (j >= 0 && current < arr[j]) {// Here we will checking the current element is less than the previous
                                                // element or not if it is less than the previous element then we will
                                                // do swaping works.
                arr[j + 1] = arr[j];// here apply.
                j--;// because we will checking in the reverse order.
            }
            arr[j + 1] = current;// Here we will put the current element in its correct position.
        }
        printArray(arr);// Function calling.
    }// Here the time complexity is also O(n^2)
}

import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
}

import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 1 || j == 1 || i == 4 || j == 5) {
                    System.err.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();

        }
    }
}

import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {// Here row numnbers means a column numbers
                System.out.print("*");

            }
            System.out.println();
        }
    }
}

import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        for (int i = 4; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {// Here row numnbers means a column numbers
                System.out.print("*" + " ");

            }
            System.out.println();
        }
    }
}

import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            // For print spaces
            for (int j = 1; j <= n - i; j++) {// Here row numnbers means a column numbers
                System.out.print(" ");
            }
            // For print stars
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();

        }
    }
}

import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        int n = 5;
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();

        }
    }
}

Pattern name
is Flayed Triangle
.
import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        int n = 5;
        int number = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(number + " ");
                number++;
            }
            System.out.println();

        }
    }
}

import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print("1" + " ");// even value
                } else {
                    System.out.print("0" + " ");// odd value
                }
            }
            System.out.println();
        }
    }
}

import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        int n = 5;
        // 1. upper half
        for (int i = 1; i <= n; i++) {
            // 1st part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Spaces
            int spaces = 2 * (n - i);
            for (int k = 1; k <= spaces; k++) {
                System.out.print(" ");
            }
            // 2nd part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 2 Lower half
        for (int i = n; i >= 1; i--) {
            // 1st part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Spaces
            int spaces = 2 * (n - i);
            for (int k = 1; k <= spaces; k++) {
                System.out.print(" ");
            }
            // 2nd part
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}

// Solid Rombus pattern
import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        int n = 6;
        for (int i = 1; i <= n; i++) {
            // Spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Stars
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

// Number Pyramid pattern
import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            // Spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Stars
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}

// Palindromic Pattern
import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            // Spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Numbers
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }
            for (int j = 2; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

// Print the diamond pattern
import java.util.*;

public class Pattern {
    public static void main(String args[]) {
        int n = 4;
        // Upper half
        for (int i = 1; i <= n; i++) {
            // Spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Stars
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // Lower half
        for (int i = n; i >= 1; i--) {
            // Spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Stars
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}

String Builders
are mutable
in java
languege
import java.util.*;

public class SB {
    public static void main(String args[]) {
        StringBuilder sb = new StringBuilder("Tejas");

        for (int i = 0; i < sb.length() / 2; i++) {
            int front = i;
            int back = sb.length() - 1 - i;
            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);
            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);
            System.out.println(sb);
        }
    }
}

Permutation

import java.util.*;

public class LL {
    Node head;
    private int size;

    LL() {// This is a list constructer
        this.size = 0;
    }

    class Node {
        String data;// Head node
        Node next;// Point to the next node

        Node(String data) { // constructor Variable Fuction is using here for point our data
            this.data = data;// Point to the first node
            this.next = null;// Point to the null data
            size++;
        }
    }

    // //Add first , last position
    // //For first position
    public void addFirst(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // For last position
    public void addLast(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;// Here current node is using to traxk a location
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }

    // Print the list
    public void printList() {
        if (head == null) {
            System.out.println("List is Empty");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + "-->");
            currNode = currNode.next;
        }
        System.out.println("Null");
    }

    // Delete first
    public void deleteFirst() {
        if (head == null) {
            System.out.println("The list is empty!");
            return;
        }
        size--;
        head = head.next;// here is delete because head's next cut the connection of head and making
                         // their next is head
    }

    // Delete Last
    public void deleteLast() {
        if (head == null) {
            System.out.println("The list is empty!");
            return;
        }
        size--;
        if (head.next == null) {
            head = null;
            return;
        }
        Node secondLast = head;
        Node lastNode = head.next;
        while (lastNode.next != null) {
            lastNode = lastNode.next;// Delete and deleting a last node because head's next to next is delete head
            secondLast = secondLast.next;// Here Pointing a null node bacause head next is always null in singular
                                         // linkedlist
        }
        secondLast.next = null;
    }

    public int getSize() {
        return size;
    }

    public static void main(String args[]) {
        LL list = new LL();
        list.addFirst("s");
        list.addFirst("a");
        list.addFirst("j");
        list.addFirst("e");
        list.addFirst("T");
        list.printList();
        list.addLast("!");
        list.printList();
        list.deleteLast();
        list.printList();
        System.out.println(list.getSize());
    }

}

/*
 * What is BST ?
 * 
 * @ Left Subtree Nodes < Root
 * 
 * @ Right Subtree Nodes > Root
 * 
 * @ Left and Right Subtrees are also BST with no duplicates
 * 
 * $. "Special Property "
 * Inorder Traversal of a BST gives nodes in sorted Sequence.
 * 
 * & Inorder Traversal --> Left Subtree --> Root --> Right Subtree
 * & Preorder Traversal --> Root --> Left Subtree --> Right Subtree
 * & Postorder Traversal --> Left Subtree --> Right Subtree --> Root
 * 
 * 
 * #. In Binary Search Tree Have a sequence of Inorder Traversal is always
 * Sorted Sequence.
 * 
 * %. Stratergy
 * "Most problems will be solved using recursion i.e. by dividibg into
 * subproblems & making
 * recursive calls on Subtrees."
 * 
 */

// BFS Graph
// DFS Graph
import java.util.*;

public class Classroom {

    static class Edge {
        int source;
        int destination;
        int weight;

        public Edge(int s, int d, int w) {
            this.source = s;
            this.destination = d;
            this.weight = w;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0, 2, 2));

        graph[1].add(new Edge(1, 2, 10));
        graph[1].add(new Edge(1, 3, 0));

        graph[2].add(new Edge(2, 0, 2));
        graph[2].add(new Edge(2, 1, -1));
        graph[2].add(new Edge(2, 3, 10));

        graph[3].add(new Edge(3, 1, -1));
        graph[3].add(new Edge(3, 1, 0));
    }

    public static void bfs(ArrayList<Edge> graph[], int V) {

        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[V];

        q.add(0); // starting node

        while (!q.isEmpty()) {

            int curr = q.remove();

            if (vis[curr] == false) {

                System.out.print(curr + " ");
                vis[curr] = true;

                for (int i = 0; i < graph[curr].size(); i++) {

                    Edge e = graph[curr].get(i);
                    q.add(e.destination);
                }
            }
        }
    }

    public static void dfs(ArrayList<Edge> graph[], int curr, boolean vis[]) {

        System.out.print(curr + " ");
        vis[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {

            Edge e = graph[curr].get(i);

            if (vis[e.destination] == false) {
                dfs(graph, e.destination, vis);
            }
        }
    }

    public static void main(String args[]) {

        int V = 4;

        ArrayList<Edge> graph[] = new ArrayList[V];

        createGraph(graph);
        boolean vis[] = new boolean[V];
        for (int i = 0; i < V; i++) {
            if (vis[i] == false) {
                dfs(graph, i, vis);

            }
        }
        // bfs(graph, V);
        // dfs(graph,i,vis);

        System.out.println();
    }
}
