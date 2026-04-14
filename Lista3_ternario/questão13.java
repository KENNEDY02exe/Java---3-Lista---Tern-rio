package Lista3_ternario;

import java.util.Scanner;

public class questão13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ano;
        System.out.println("Digite um ano");
        ano=sc.nextInt();

        String bissexto = ((ano % 4==0 && ano % 100 !=0) || (ano %400==0)) ? "O ano e bissexto" : "O ano não e bissexto";

        System.out.println(bissexto);
        sc.close();
    }
}
