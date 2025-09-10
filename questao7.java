import java.util.Scanner;
public class questao7 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("digite o valor do produto>>> ");
        Float produto= input.nextFloat();
        System.out.println("informe a taxa>>> ");
        float taxa = input.nextFloat();
        System.out.println("informe o tempo");
        float tempo = input.nextFloat();
       
        float prestação = produto + (produto * (taxa / 100) * tempo);
        System.out.println("o valor da prestação atrasada com juros é>>>" + prestação);
        input.close();
    }
       
       
}
