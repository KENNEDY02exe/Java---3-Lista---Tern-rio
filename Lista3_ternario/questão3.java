package Lista3_ternario;

import java.util.Scanner;

public class questão3 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);

        double temperatura;
        System.out.println("Digite a temperatura em Celsius: ");
        temperatura = sc.nextDouble();
        sc.close();

        String condicao = (temperatura < 40) ? "Temperatura dentro dos limites normais" : "Temperatura extremamente alta";
        System.out.println(condicao);

    }
}
