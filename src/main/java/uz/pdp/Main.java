package uz.pdp;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Scanner scanner = new Scanner(System.in);
        System.out.println("A: ");
        int summ = 0;
        int a = scanner.nextInt();
        for (; a > 0 ; a/=10) {
            int lastnumer = a%10;
            summ = summ*10+lastnumer;
            System.out.println(summ);
    
        }
    //nega fordan tashqariga yozmading
    }
} ///sen o`zgartirganingni pull qilmasdan chaqiryapman nima bo`larkin deb

