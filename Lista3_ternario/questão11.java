package Lista3_ternario;

import java.util.Scanner;

public class questão11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;
        System.out.println("Digite um numero , e logo apos confira se ele é divisivel por 5");
        System.out.println("Digite um número:");
        num=sc.nextInt();
        sc.close();

        String divisivel =(num %5 == 0) ?"divisivel":"não é divisivel";
        System.out.println(divisivel);
    }
}
