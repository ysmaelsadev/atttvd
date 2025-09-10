import java.util.Scanner;
public class questao10 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("informe o tempo percorrido >>> ");
        float tempo = input.nextFloat();
        System.out.println("informe a velocidade>>> ");
        float velocidade= input.nextFloat();
        
        float distancia= tempo*velocidade;
        System.out.println("A distancia é"+ distancia);

        float combustivelusado= distancia / 16;
        System.out.println("o combustivel gasto foi>>>>"+ combustivelusado);
        input.close();
   }
}
