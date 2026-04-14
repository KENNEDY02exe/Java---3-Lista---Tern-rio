package Lista3_ternario;

import java.util.Scanner;

public class questão15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double A,B,C;
        System.out.println("Digite 3 números para forma um triangulo");
        System.out.println("insira o primeiro lado");
        A= sc.nextDouble();;
        System.out.println("Insira o segundo lado");
        B= sc.nextDouble();
        System.out.println("insira o terceiro lado");
        C= sc.nextDouble();
        String resultado=(A+B>C && A+C>B && B+C>A) ? "Forma um triangulo" :"Não forma um triangulo";
        System.out.println(resultado);

        sc.close();

    }
}
