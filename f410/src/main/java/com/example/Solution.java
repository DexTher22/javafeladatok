package com.example;

import java.util.Scanner;

public class Solution {
    
    private static Scanner sc = new Scanner(System.in);
    private static double getNumber(){

        double number = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Adjon meg egy szamot: ");
            String numberStr = sc.nextLine();

            try{
                number = Double.parseDouble(numberStr);
                valid = true;
            }catch(NumberFormatException e) {
                System.err.println(e.getMessage()); 
            }
        }
        return number;

    }

    public static void getResult() {

        double number1 = getNumber();
        double number2 = getNumber();
        double result = 0;

        if (number1 > number2){

            System.out.println("Az első szám volt nagyobb");
            result = number1 / number2;

        }else {

            System.out.println("A második szám volt nagyobb");
            result = number2 / number1;
            
        }
        System.out.println("Az eredmény: " + result);
        sc.close();
    }
}
