import java.util.Scanner;
public class questao8 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
        
        System.out.print("insira o valor da temperatura em farenhait>>> ");
        Float  farenhait = input.nextFloat();
        float C = (farenhait - 32) * (5f/9f);
        System.out.println("Valor em celsius>>>>: "+ C);
        input.close();
        

    }
    
}





