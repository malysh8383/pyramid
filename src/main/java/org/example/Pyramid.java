package org.example;

import java.util.Scanner;

public class Pyramid {
    private int h;

    public Pyramid(int h) {
        this.h = h;
    }


    public static void draw(int h) {

        for (int i = 1; i <= h; i++) {

            for (int j = 1; j <= h-i; j++) {

                System.out.print(" ");
            }
            for (int k = 1; k <= 2*i-1; k++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }
}

