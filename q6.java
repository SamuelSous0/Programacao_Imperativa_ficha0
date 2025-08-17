public class q6 {
    public static void main(String[] args) {
        int n = 5;
        String sla = "*";
        String slasla = "";
        
        
        if (n < 1 || n > 20) {
            System.out.println();
        } else {
            for (int i = 1; i <= n; i++) {
                slasla += sla;
            }
            for (int i = 1; i <= n; i++) {
                System.out.println(slasla);
            }
        }

    }
}
