package Lista3_ternario;

import java.util.Scanner;

public class questão7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, num2, num3;
        System.out.println("Digite 3 numeros e indique qual deles e o maior:");
        System.out.println("Insira o primeiro número");
        num = sc.nextInt();
        System.out.println("Insira o segundo número");
        num2 = sc.nextInt();
        System.out.println("Insira o terceiro número");
        num3 = sc.nextInt();

        int Maior = (num > num2 && num > num3) ? num :
                (num2 > num && num2 > num3) ? num2 :
                        num3;
        System.out.println("Maior " + Maior);


    }
}
