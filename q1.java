//1.“Min Volume”, caso volume seja menor ou igual a 0;
//2.“Low Volume”, caso volume seja maior que 0 e menor ou igual a 25;
//3.“Medium Volume”, caso volume seja maior que 25 e menor que ou igual a 75;
//4.“High Volume”, caso volume seja maior que 75 e menor que 100;
//5.“Max Volume”, caso volume seja maior ou igual à 100.

import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 5; i++) {
            System.out.println(volume(sc.nextInt()));
        }
    }

    public static String volume(int volume) {
        if (volume <= 0) {
            return "Min volume";
        } else if (volume <= 25) {
            return "Low volume";
        } else if (volume <= 75) {
            return "Medium volume";
        } else if (volume < 100) {
            return "High volume";
        } else return "Max volume";
    }
}