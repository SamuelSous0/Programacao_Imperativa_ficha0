import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int livrosNaMochila = 0;
        int totalpeso = 0;

        while (totalpeso <= 18) {
            System.out.println("Peso do proximo livro:");
            totalpeso += sc.nextInt();

            if (totalpeso <= 18) {
                livrosNaMochila++;
            }
        }

        System.out.println(livrosNaMochila);
    }
}
