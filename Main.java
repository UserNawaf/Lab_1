import java.awt.desktop.SystemSleepEvent;
import java.util.Scanner;





                                       // Nawaf AL Jehani
                                          // LAB 01
                                         // 26 nov 2026


public class Main {
    public static void main(String[] args) {

// Q1 :  Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
//two numbers , takes two numbers as input
        Scanner input = new Scanner(System.in);


        int fristnum;
        int secondtnum;
        System.out.println("Input frist numbers ");
        fristnum = input.nextInt();
        System.out.println("Input second numbers ");
        secondtnum = input.nextInt();

        int addition = (fristnum + secondtnum);
        System.out.println(fristnum + " + " + secondtnum + " = " + addition);

        int sum = fristnum - secondtnum;
        System.out.println(fristnum + " - " + secondtnum + " = " + sum);
        int multiply = (fristnum * secondtnum);
        System.out.println(fristnum + " x " + secondtnum + " = " + multiply);

        int divide = fristnum / secondtnum;
        System.out.println(fristnum + " / " + secondtnum + " = " + divide);

        int remainderTwonumbers = fristnum % secondtnum;
        System.out.println(fristnum + " mod " + secondtnum + " = " + divide);


// Q2 :  Write a Java program that takes a number as input and prints its multiplication table up to


        System.out.println("Please enter number");
        int numberQuestion2 = input.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numberQuestion2 + " x " + i + " = " + (numberQuestion2 * i));
        }


// 3. Write a Java program to print the area and perimeter of a circle.


        double radius = 7.5;
        double perimeter = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;

        System.out.println("Perimeter is = " + perimeter);
        System.out.println("Area is = " + area);


        // Q4 : Java program to find out the average of a set of integers

        System.out.println("Enter the count of numbers:");
        int count = input.nextInt();

        int sum_Q4 = 0;
        for (int i = 1; i <= count; i++) {
            System.out.println("Enter an integer:");
            sum_Q4 += input.nextInt();
        }

        double average = sum_Q4 / count;
        System.out.println("The average is: " + average);


        // Q5 : Write a Java program that accepts three integers as input, adds the first two integers
        //together, and then determines whether the sum is equal to the third integer.


        System.out.println("Input the frist number");
        int fristinput = input.nextInt();

        System.out.println("Input the second number");
        int secondinput = input.nextInt();

        System.out.println("Input the third number");
        int thirdinput = input.nextInt();

        boolean result = (fristinput + secondinput) == thirdinput;
        System.out.println("The result is: " + result);


// Q6. Write a Java program to reverse a word.
        System.out.println("Input a word: ");
        String word = input.next();

        String reverseed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reverseed += word.charAt(i);
        }

        System.out.println("Reverse word: " + reverseed);


        // Q7 : Java program to check whether the given number is even or odd


        System.out.println("Enter numbers");
        int numberstext = input.nextInt();
        if (numberstext % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("odd");
        }


        // َQ8 : - Java program to convert the temperature in Centigrade to Fahrenheit

        System.out.println("Enter temperature in Centigrade:");
        double centigrade = input.nextInt();

        double fahrenheit = (centigrade * 9.0 / 5.0) + 32;

        System.out.println("Temperature in  Fahrenheit is: " + fahrenheit);


        // Q9 : Write a Java program that takes a string and a number from the user,then prints the
        //character in the given index.


        input.nextLine();

        System.out.print("Input a string: ");
        String text = input.nextLine();

        System.out.print("Input a number: ");
        int index = input.nextInt();

        System.out.println(text.charAt(index));


        // 10. Write a Java program to print the area and perimeter of a rectangle:


        double width = 5.6;
        double height = 8.5;

        double area_Q10 = width * height;
        double perimeter_Q10 = 2 * (width + height);


        System.out.println("Area is " + area_Q10);
        System.out.println("Perimeter is " + perimeter_Q10);


        // Q11 : 11. Write a Java program to compare two numbers.

        System.out.print("Input first integer: ");
        int number_q11 = input.nextInt();

        System.out.print("Input second integer: ");
        int number_q112 = input.nextInt();

        if (number_q11 != number_q112)
            System.out.println(number_q11 + " != " + number_q112);
        if (number_q11 < number_q112)
            System.out.println(number_q11 + " < " + number_q112);
        if (number_q11 <= number_q112)
            System.out.println(number_q11 + " <= " + number_q112);


// Q12 : Write a Java program to convert seconds to hours, minutes and seconds.

        System.out.print("Input seconds: ");
        int totalSeconds = input.nextInt();

        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        System.out.println(hours + ":" + minutes + ":" + seconds);


        // Q13 :  Write a Java program that accepts four integers from the user and prints equal if all
        //four are equal, and not equal otherwise.

        System.out.println("Input Frist Numbers");

        int fristinputt = input.nextInt();

        System.out.println("Input second Numbers");
        int secinputt = input.nextInt();


        System.out.println("Input third Numbers");
        int thirdinputt = input.nextInt();


        System.out.println("Input fourth Numbers");

        int fourthinputt = input.nextInt();

        if (fristinputt == secinputt && secinputt == thirdinputt && thirdinputt == fourthinputt) {
            System.out.println("Numbers are equal ");
        } else {
            System.out.println("Numbers are not equal!");
        }

        // Q14:  Write a Java program that reads an integer and check whether it is negative, zero, or
        //positive

        System.out.println("Please Enter your number");
        int numbbers_q14 = input.nextInt();
        if (numbbers_q14 >= 1) {
            System.out.println("positive");
        }


        if (numbbers_q14 == 0) {
            System.out.println("zero");
        }


        if (numbbers_q14 <= -1) {
            System.out.println("negative");
        }


        // Q15 : 15.Write a program to enter the numbers till the user wants and at the end it
        //should display the count of positive, negative and zeros entered (End loop use -1 ,
        //Don’t count -1)

nt positive = 0;
int negative = 0;
int zero = 0;

int number_q15 = input.nextInt();

while (number_q15 != -1) {
    if (number_q15 > 0) {
        positive++;
    } else if (number_q15 < 0) {
        negative++;
    } else {
        zero++;
    }
    number_q15 = input.nextInt();
}

System.out.println(positive + " positives");
System.out.println(zero + " zero");
System.out.println(negative + " negatives");







      

        // Q16 : Write a program that prompts the user to input an integer and then outputs the
//number with the digits reversed.





System.out.print("Enter a number: ");
int number_q16 = input.nextInt();
int reversed = 0;

while (number_q16 != 0) {
    int digit = number_q16 % 10;
    reversed = reversed * 10 + digit;
    number_q16 = number_q16 / 10;
}

System.out.println(reversed);








    // 17 : 
      System.out.print("enter the number : ");
int number_q17 = input.nextInt();
int large = number_q17;
int small = number_q17;

System.out.print("Do you want to continue? (y/n): ");
String answer = input.next();

while (answer.equals("y")) {
    System.out.print("enter the number : ");
    number_q17 = input.nextInt();

    if (number_q17 > large) {
        large = number_q17;
    }
    if (number_q17 < small) {
        small = number_q17;
    }

    System.out.print("Do you want to continue? (y/n): ");
    answer = input.next();
}

System.out.println("the large number : " + large);
System.out.println("the small number : " + small);




      


        // Q18 :  Determine and print the number of times the character ‘a’ appears in the input
        //entered by the user.

        input.nextLine();
        System.out.println("Enter String:");
        String text_q18 = input.nextLine();
        int count8 = 0;
        for (int i = 0; i < text_q18.length(); i++) {
            if (text_q18.charAt(i) == 'a') {
                count8++;
            }
        }
        System.out.println("Number of a's: " + count8);
            }

        }







































