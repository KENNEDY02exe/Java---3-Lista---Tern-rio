package Lista3_ternario;

import java.util.Scanner;

public class questão14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nota;
        System.out.println("Insira a nota do aluno(a)");
        nota=sc.nextInt();
        String resultado =(nota>=7)?"O aluno esta aprovado" : "O aluno esta reprovado";
        System.out.println(resultado);
        sc.close();
    }
}
