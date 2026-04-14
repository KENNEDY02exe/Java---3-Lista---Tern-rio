package Lista3_ternario;

import java.util.Scanner;

public class questão1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salario;
        System.out.println("Digite o salário: ");
        salario = sc.nextDouble();
        sc.close();

        String Sba  = (salario < 2000) ? "Salário baixo" : "Salário alto";
        System.out.println(Sba);
    }
}
