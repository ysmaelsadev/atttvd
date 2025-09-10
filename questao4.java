import java.util.Scanner;

public class questao4 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Insira o peso ");
        Float  peso = input.nextFloat();
        System.out.print("insira a altura");
        float altura = input.nextFloat();
        float imc=peso/(altura
        *altura);

        System.out.print("o seu imc é >>>>"+ imc);
        input.close();
    }
}
