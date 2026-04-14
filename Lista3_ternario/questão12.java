package Lista3_ternario;

import java.util.Scanner;

public class questão12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1,num2,num3;
        System.out.println("Insira  tres números , e determine qual deles é o maior:");
        System.out.println("Insira o primeiro número:");
        num1=sc.nextInt();
        System.out.println("Insira o segundo número:");
        num2=sc.nextInt();
        System.out.println("Digire o terceiro número:");
        num3=sc.nextInt();

      int Maior =  (num1>num2 && num1>num3 )? num1 :
              (num2 > num1 && num2 > num3)? num2 :
                      num3;

      int Menor =  (num1<num2 && num1<num3 )? num1 :
                (num2 < num1 && num2 < num3)? num2 :
                        num3;

      System.out.println("Maior: "+Maior);
      System.out.println("Menor: "+Menor);
    }
}
