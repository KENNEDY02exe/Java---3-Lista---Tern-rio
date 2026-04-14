package Lista3_ternario;

import java.util.Scanner;

public class questão6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade;
        System.out.println("Insira sua idade:");
        idade= sc.nextInt();
        sc.close();

        String fe = (idade > 0 && idade <= 12) ? "Infantil" :
                (idade > 12 && idade <= 17) ? "Adolescente":
                        (idade > 17 && idade <= 64) ? "Adulto" :
                                "idoso";

        System.out.println(fe);
    }
}

