import java.util.Scanner;
    public class questao9 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
        
        System.out.print("insira o valor da base maior>>>  ");
        Float  B = input.nextFloat();
        
        System.out.println("insira o valor da base menor>>>");
        Float b= input.nextFloat();
        System.out.println("insira o valor da altura >>>>");
        Float h= input.nextFloat();
        float trapezio = ((B+b)*h)/2;
        System.out.println("a área do trapézio é >>>"+ trapezio);
        input.close();
        

    }
    
}