import java.util.Scanner;

public class questao2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        System.out.print("insira a base ");
        float lado1= entrada.nextFloat();
        System.out.print("insira a altura ");
        float lado2= entrada.nextFloat();
    
        float triangulo= lado1*lado2/2;
        System.out.println("a area do triangulo é >>>>"+triangulo);
        entrada.close();
        
        

    }
    
}
