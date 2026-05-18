/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.madhu.quiz;



/**
 *
 * @author madhu
 */

   import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("===== JAVA QUIZ APP =====");

        // Question 1
        System.out.println("\n1. Which keyword is used for inheritance in Java?");
        System.out.println("a) implements");
        System.out.println("b) extends");
        System.out.println("c) inherit");
        System.out.print("Enter answer: ");
        String ans1 = sc.nextLine();

        if (ans1.equalsIgnoreCase("b")) {
            System.out.println("Correct Answer ✅");
            score++;
        } else {
            System.out.println("Wrong Answer ❌ Correct is b) extends");
        }

        // Question 2
        System.out.println("\n2. Which method is the entry point of Java program?");
        System.out.println("a) start()");
        System.out.println("b) run()");
        System.out.println("c) main()");
        System.out.print("Enter answer: ");
        String ans2 = sc.nextLine();

        if (ans2.equalsIgnoreCase("c")) {
            System.out.println("Correct Answer ✅");
            score++;
        } else {
            System.out.println("Wrong Answer ❌ Correct is c) main()");
        }

        // Question 3
        System.out.println("\n3. Java supports multiple inheritance using?");
        System.out.println("a) classes");
        System.out.println("b) interfaces");
        System.out.println("c) objects");
        System.out.print("Enter answer: ");
        String ans3 = sc.nextLine();

        if (ans3.equalsIgnoreCase("b")) {
            System.out.println("Correct Answer ✅");
            score++;
        } else {
            System.out.println("Wrong Answer ❌ Correct is b) interfaces");
        }

        // Final Score
        System.out.println("\n===== QUIZ COMPLETED =====");
        System.out.println("Your Score: " + score + "/3");

        if(score == 3)
        {
            System.out.println("Excellent 🎉");
        } else if (score == 2) {
            System.out.println("Good Job 👍");
        } else {
            System.out.println("Keep Practicing 📚");
        }

        sc.close();
    }
}
    

