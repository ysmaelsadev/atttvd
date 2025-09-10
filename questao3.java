import java.util.Scanner;

public class questao3 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.print("Insira o valor em reais >>>");
        float reais = input.nextFloat();
        System.out.print("digite o valor da cotação >>>");
        float cota= input.nextFloat();

        float valordolar=reais/cota;
        System.out.print("o valor em dolar é >>> "+valordolar+"dolares");
        input.close();
    }
}
