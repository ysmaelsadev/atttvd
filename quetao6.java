import java.util.Scanner;

public class quetao6 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("digite o comprimento >>>");
        float comprimento= input.nextFloat();
        System.out.print("digite a altura >>>");
        float altura= input.nextFloat();
        System.out.print("digite a largura >>>");
        float largura= input.nextFloat();
        float volume= comprimento*altura*largura;
        System.out.println(" o volume é >>>>"+ volume);
        input.close();

    }
}
