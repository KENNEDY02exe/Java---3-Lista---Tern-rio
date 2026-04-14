package Lista3_ternario;

import java.util.Scanner;

public class questão4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;

        System.out.println("Digite a idade e descubra se é maior ou menor de idade: ");
        idade = sc.nextInt();
        sc.close();

        String mn = (idade >= 18) ? "Maior de idade" : "Menor de idade";
        System.out.println(mn);
    }
}
