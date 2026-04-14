package Lista3_ternario;

import java.util.Scanner;

public class questão10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero1, numero2;

        System.out.println("Digite dois números e vejam se eles são iguais");
        System.out.println("Digite o primeiro número:");
        numero1 = sc.nextInt();
        System.out.println("Digite o segundo número:");
        numero2 = sc.nextInt();
        sc.close();

        String igual = (numero1 == numero2) ? "Igual" : "Diferente";

        System.out.println(igual);
    }
}
