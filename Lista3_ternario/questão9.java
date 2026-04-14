package Lista3_ternario;

import java.util.Scanner;

public class questão9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int temperatura;

        System.out.println("Digite a temperatura em graus Celcius: ");
        temperatura = sc.nextInt();
        sc.close();

        String estado = (temperatura < 15) ? "Frio" :
                (temperatura >= 15 && temperatura <= 25) ? "Agradável" :
                        "Quente";

        System.out.println(estado);
    }
}
