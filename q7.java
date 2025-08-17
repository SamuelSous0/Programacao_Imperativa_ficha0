public class q7 {
    public static void main(String[] args) {
        int n = 5;
        String sla = "*";

        if (n < 2 || n > 20) {
            System.out.println("Valor inválido!");
        } else {
            for (int i = 1; i <= n; i++) {
                String linha = "";
                for (int j = 0; j < i; j++) {
                    linha += sla;
                }
                System.out.println(linha);
            }

            for (int i = n - 1; i >= 1; i--) {
                String linha = "";
                for (int j = 0; j < i; j++) {
                    linha += sla;
                }
                System.out.println(linha);
            }
        }
    }
}
