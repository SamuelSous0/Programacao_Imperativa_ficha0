// Δ=b
//2−4 ac .

public class q3 {
    public static void main(String[] args) {
        System.out.println(baskhara(8,24,18));


    }
    public static double Δ(int a, int b, int c) {
            return (b * b) - 4 * a * c;
    }
    public static String baskhara(int a, int b, int c) {
        double delta = Δ(a, b, c);

        // Δ>0 , então existem duas raízes reais x1 e x2 em que x1≠x 2
        if ( delta > 0) {
            double x1 = -b+Math.sqrt(delta)/2*a;
            double x2 = -b-Math.sqrt(delta)/2*a;
            return "As raizes são "+x1+" e "+x2+".";
        }
        // Δ=0 , então x1=x2 e existe apenas uma raiz real;
        else if (delta == 0) {
            double x = (-b) / (2.0 * a);
            return "Única raiz é " + x + ".";
        }
        // Δ<0 , então não existe raiz real.
        else return "Não ah raizes";


    }


}
