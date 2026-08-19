// import java.util.*;
// public class Main {
//     public static void main(String args[]){
//         System.out.println("Enter Your Languege 1 for Hindi, 2 for English, 3 for French");   
//         Scanner sc = new Scanner(System.in);
//         int button = sc.nextInt();
//         switch(button){
//             case 1: System.out.println("Hello!");
//             break;
//             case 2: System.out.println("Namaste!"); 
//             break;
//             case 3: System.out.println("Bonjour!"); 
//             break;
//             default: System.out.println("Hamba Hamba Hamba Rumba Rumba Mumba Mumba Dumba!");
//             break;
//         }
        
    
// }
// }

// import java.util.*;
// public class Main{
//     public static void main(String args[]){
//         System.out.println("Enter two numbers:");
//             Scanner sc = new Scanner(System.in);
//             int a = sc.nextInt();
//             int b = sc.nextInt();
//         System.out.println(("Enter s for sum, p for product, d for division , dif for difference"));
//         String button = sc.next();
//         switch(button){
//             case "s": System.out.println(a+b);
//                 break;
//             case "p": System.out.println(a*b);
//                 break;
//             case "d": System.out.println(a/b);
//                 break;
//             case "dif": System.out.println(a-b);
//                 break;
//             default: System.out.println("Invalid input!");
//                 break;
//         }
    
// }
// }

// import java.util.*;
// public class Main{
//     public static void main(String args[]){
//         System.out.println("Enter j for january, f for february, m for march, a for april, ma for may, jn for june, jl for july, au for august, s for september, o for october, n for november and d for december");
//         Scanner sc = new Scanner(System.in);
//         String button = sc.next();
//         switch(button){
//             case "j": System.out.println("January has 31 days");
//                 break;
//             case "f": System.out.println("February has 28 days");
//                 break;
//             case "m": System.out.println("March has 31 days");
//                 break;
//             case "a": System.out.println("April has 30 days");
//                 break;
//             case "ma": System.out.println("May has 31 days");
//                 break;
//             case "jn": System.out.println("June has 30 days");
//                 break;
//             case "jl": System.out.println("July has 31 days");
//                 break;
//             case "au": System.out.println("August has 31 days");
//                 break;
//             case "s": System.out.println("September has 30 days");
//                 break;
//             case "o": System.out.println("October has 31 days");
//                 break;
//             case "n": System.out.println("November has 30 days");
//                 break;
//             case "d": System.out.println("December has 31 days");
//                 break;
//             default: System.out.println("Invalid input!");
//                 break;
//         }
//     }

// }

// import java.util.*;
// public class Main{
//     public static void main(String args[]){
//         int i = 0;
//         do{
//             System.out.println("Hello World!");//Do always print firstly that's later do loop doing any work.
//             i++;
//         }
//         while(i<=10);//Do loop dont care condition if true of false but it always print at firstly.
            
//     }
// }

    import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int input;
        int marks;

        do {
            System.out.println("Enter your marks:");
            marks = sc.nextInt();

            if (marks >= 90 && marks <= 100) {
                System.out.println("Your grade is A+");
            } else if (marks >= 80 && marks < 90) {
                System.out.println("Your grade is A");
            } else if (marks >= 70 && marks < 80) {
                System.out.println("Your grade is B+");
            } else if (marks >= 60 && marks < 70) {
                System.out.println("Your grade is B");
            } else if (marks >= 50 && marks < 60) {
                System.out.println("Your grade is C+");
            } else if (marks >= 40 && marks < 50) {
                System.out.println("Your grade is C");
            } else if (marks >= 30 && marks < 40) {
                System.out.println("Your grade is D+");
            } else if (marks >= 20 && marks < 30) {
                System.out.println("Your grade is D");
            } else if (marks >= 0 && marks < 20) {
                System.out.println("Your grade is F");
            } else {
                System.out.println("Invalid input! Please enter between 0 and 100.");
            }

            System.out.println("Enter 1 to continue, 0 to exit:");
            input = sc.nextInt();

        } while (input != 0);

        System.out.println("Program Ended!");
        sc.close();
    }
}
