package Lista3_ternario;

import java.util.Scanner;

public class questão5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade;

        System.out.println("Digite a idade e descubra se pode votar: ");
        idade = sc.nextInt();
        sc.close();

        String pv = (idade < 16) ? "Não pode votar" : "Pode votar";
        System.out.println(pv);

    }
}
