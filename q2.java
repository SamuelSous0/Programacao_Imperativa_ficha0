//Faça um programa que receba 3 (três) números inteiros e os apresente na ordem
//decrescente
//(int)(Math.random() * 101),(int)(Math.random() * 101),(int)(Math.random() * 101))




public class q2 {
    public static void main(String[] args) {
        System.out.println(ordemdecrecente((int)(Math.random() * 101),(int)(Math.random() * 101),(int)(Math.random() * 101)));
    }
    public static String ordemdecrecente(int n1, int n2, int n3) {
        int maiorNumero = n1;
        int segundoMaiorNumero = n2;
        int terceroMaiorNumero = n3;

        if (n1 > n2 && n1 > n3) {
            maiorNumero = n1;
           if (n2 > n3) {
               segundoMaiorNumero = n2;
           } else terceroMaiorNumero = n2;
        } else if (n2 > n1 && n2 > n3) {
            maiorNumero = n2;
            if (n1 > n3) {
                segundoMaiorNumero = n1;
            } else {
                terceroMaiorNumero = n1;
            }
        } else if (n3 > n1 && n3 > n2) {
            maiorNumero = n3;
            if (n1 > n2) {
                segundoMaiorNumero = n1;
            } else {
                terceroMaiorNumero = n1;
            }
        }

        String intervalo1=maiorNumero==segundoMaiorNumero?"=":">";
        String intervalo2=segundoMaiorNumero==terceroMaiorNumero?"=":">";
        return maiorNumero+""+intervalo1+""+segundoMaiorNumero+""+intervalo2+""+terceroMaiorNumero;
    }
}
