package Lista3_ternario;

import java.util.Scanner;

public class questão2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double preco, precoF, desconto;

        System.out.println("Digite o preço do produto: ");
        preco = sc.nextDouble();
        sc.close();

        desconto = (preco < 100 ) ? preco * 0.1 : 0;
        precoF = preco - desconto;

        System.out.println("Preço final: "+precoF);



    }
}
