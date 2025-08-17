public class q4 {
    public static void main(String[] args) {
        System.out.println(signo(29,2,1991));
    }

    public static String signo(int dia, int mes, int ano) {
        int diasMes = diasmeses(mes,ano);
        if (diasMes == 0) {
            return "Data invalida";
        }
        if (dia < 1 || dia > diasMes) {
            return "Data invalida";
        }

        if ((mes == 3 && dia >= 21) || (mes == 4 && dia <= 19 )) {return "Aries";}
        if ((mes == 4 && dia >= 20) || (mes == 5 && dia <= 20 )) {return "Touro";}
        if ((mes == 5 && dia >= 21) || (mes == 6 && dia <= 21 )) {return "Gemeos";}
        if ((mes == 6 && dia >= 22) || (mes == 7 && dia <= 22 )) {return "Câncer";}
        if ((mes == 7 && dia >= 23) || (mes == 8 && dia <= 22 )) {return "Leão";}
        if ((mes == 8 && dia >= 23) || (mes == 9 && dia <= 22 )) {return "Virgem";}
        if ((mes == 9 && dia >= 23) || (mes == 10 && dia <= 21 )) {return "Libra";}
        if ((mes == 10 && dia >= 22) || (mes == 11 && dia <= 19 )) {return "Escorpião";}
        if ((mes == 11 && dia >= 22) || (mes == 12 && dia <= 21 )) {return "Sagitario";}
        if ((mes == 12 && dia >= 22) || (mes == 1 && dia <= 19 )) {return "Capricornio";}
        if ((mes == 1 && dia >= 20) || (mes == 2 && dia <= 18 )) {return "Aguário";}
        if ((mes == 2 && dia >= 19) || (mes == 3 && dia <=20 )) {return "Peixes";}

        return "Data invalida";
    }

    public static boolean bissexto(int ano) {
        if (ano % 4 == 0) {
            if (ano % 100 == 0) {
                if (ano % 400 == 0) {
                    return true;
                } else {
                    return false;
                }
            } else {
                return true;
            }
        } else {
            return false;
        }

    }
    public static int diasmeses(int mes, int ano) {
        if (mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12) {
            return 31;
        } else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
           return 30;
        } else if (mes == 2) {
            if (bissexto(ano)) {
                return 29;
            } else {return 28;}

        } else return 0;
    }

}
