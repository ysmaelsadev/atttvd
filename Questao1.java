import java.util.Scanner;

public class Questao1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        System.out.print("insira a nota 1 ");
        float nota1= entrada.nextFloat();
        System.out.print("insira a nota 2 ");
        float nota2= entrada.nextFloat();
        System.out.print("insira a nota 3 ");
        float nota3= entrada.nextFloat();
        System.out.print("insira a nota 4 ");
        float nota4= entrada.nextFloat();
        float media=(nota1+nota2+nota3+nota4)/4;
        System.out.println("a média é "+ media);
        entrada.close();
    }
}
