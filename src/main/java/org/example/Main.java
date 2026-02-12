import org.example.Pyramid;

import java.util.Scanner;


public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println(" Высота пирамиды:");
    int h = scanner.nextInt();
    Pyramid mypyramid = new Pyramid(h);
    mypyramid.draw(h);
}


