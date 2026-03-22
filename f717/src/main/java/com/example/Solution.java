package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Solution {

    private static Scanner sc = new Scanner(System.in);

    private static String getName() {
     
            System.out.print("Adja meg a nevet: ");
            String name = sc.nextLine();
            return name;

    }

    private static int getIq() {

        
        int iqValue = 0;
        boolean valid = false;
        while (!valid){
            System.out.print("Adja meg az iq-t: ");
            String iqString = sc.nextLine();
            
            try {
                iqValue = Integer.parseInt(iqString);
                valid = true;

            }catch(NumberFormatException e) {
                System.err.println(e);
            }
        }

        return iqValue;
    }

    public static void task() {

        ArrayList<String> nameList = new ArrayList<>();
        ArrayList<Integer> iqList = new ArrayList<>();

        boolean stop = false;
        while (!stop){
            String name = getName();
            if(!name.equals("vege")){
                int iq = getIq();
                nameList.add(name);
                iqList.add(iq);
            }else{
                stop = true;
            }

        }
        for (int i = 0; i < nameList.size(); i++){
            int iq = iqList.get(i);
            if(iq >= 80){
                System.out.printf("%-20s %s%n", nameList.get(i), "80 feletti iq");
            }else {
                System.out.printf("%-20s %s%n", nameList.get(i), "80 alatti iq");
            }
        }
        
    }
    
}
