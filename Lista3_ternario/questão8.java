package Lista3_ternario;

import java.util.Scanner;

public class questão8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.println("Digite umm número e veja se ele é positivo e negativo: ");
        numero = sc.nextInt();
        sc.close();

        String pn = (numero > 0) ? "POSITIVO" :
                (numero == 0) ? "Zero" :
                        "NEGATIVO";

        System.out.println(pn);
    }
}
