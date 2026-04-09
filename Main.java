package org.example;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        //Q1

        System.out.println("please enter first number: ");
        int n1 = sc.nextInt();
        System.out.println("please enter second number: ");
        int n2 = sc.nextInt();
        System.out.println("please enter third number: ");
        int n3 = sc.nextInt();

        if (n1 > n2 && n1 > n3){
            System.out.println(n1 + " is the largest number.");
        }else if (n2 > n1 && n2 > n3){
            System.out.println(n2 + " is the largest number.");
        }else System.out.println(n3 + " is the largest number.");


        //Q2

        System.out.println("please enter a string: ");
        sc.nextLine();
        String txt = sc.nextLine();
        System.out.println("please enter the index: ");
        int index = sc.nextInt();

        System.out.println("The character at the given index is: " + txt.charAt(index));


        //Q3

        int sum=0;
        while (true){
            System.out.println("Please enter number: (to stop enter -1) ");
            int n4 = sc.nextInt();

            if (n4 == -1){
                break;
            }else {
                sum += n4;
            }

        }
        System.out.println("the sum of the numbers entered = " + sum);


        //Q4


        int[] arr = {10, -21 , 30, 31, -25};

        for (int i = 0 ; i < arr.length ; i++){
            if (arr[i] > 0 ){
                System.out.println(arr[i] + " Is a positive number.");
            } else if (arr[i] < 0 ) {
                System.out.println(arr[i] + " Is a negative number.");
            }else System.out.println(arr[i] + " Is zero.");
        }


        //Q5

        String[] words = {"Tuwaiq", "Bootcamp" , "Student","JAVA"};
        String shortest = words[0];

        for (int i = 0 ; i < words.length ; i++){
            if (shortest.length() > words[i].length()  ){
                shortest = words[i];
            }
        }
        System.out.println(shortest);

    }
}