package com.mthree.classroster.ui;

import java.util.Scanner;


    public class UserIOConsoleImpl implements UserIO {
        Scanner sc= new Scanner(System.in);

        @Override
        public void print(String message) {
            System.out.println(message);

        }

        @Override
        public String readString(String prompt) {
            System.out.println(prompt);
            String userInput=sc.nextLine();
            return userInput;
        }

        @Override
        public int readInt(String prompt) {
            System.out.println(prompt);
            Integer userInput = Integer.parseInt(sc.nextLine());

            return userInput;
        }

        @Override
        public int readInt(String prompt, int min, int max) {
            int userInput ;

            do {
                System.out.println(prompt);
                userInput = Integer.parseInt(sc.nextLine());

            }
            while( userInput > max || userInput <min) ;
            return userInput;
        }

        @Override
        public double readDouble(String prompt) {
            System.out.print(prompt);
            double userInput = Double.parseDouble(sc.nextLine());
            return userInput;
        }

        @Override
        public double readDouble(String prompt, double min, double max) {
            double userInput;

            do {
                System.out.println(prompt);
                userInput = Double.parseDouble(sc.nextLine());

            }while ( userInput >max || userInput <min);

            return userInput;
        }

        @Override
        public float readFloat(String prompt) {
            System.out.println(prompt);
            float userInput = Float.parseFloat(sc.nextLine());
            return userInput;
        }

        @Override
        public float readFloat(String prompt, float min, float max) {
            float userInput;

            do{
                System.out.println(prompt);
                userInput = Float.parseFloat(sc.nextLine());
            } while( userInput> max || userInput < min);
            return userInput;
        }

        @Override
        public long readLong(String prompt) {
            System.out.println(prompt);
            long userInput =Long.parseLong(sc.nextLine());
            return userInput;
        }

        @Override
        public long readLong(String prompt, long min, long max) {
            long userInput;

            do {
                System.out.println(prompt);
                userInput = Long.parseLong(sc.nextLine());
            }while(userInput> max || userInput <min);


            return userInput;
        }
    }





