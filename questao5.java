import java.util.Scanner;
public class questao5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o valor do produto >> ");
        float Valordoproduto = input.nextFloat();
        System.out.println("digite o valor do desconto aplicado >>> ");
        float desconto = input.nextFloat();
        float valordodesconto = Valordoproduto * (desconto/100);
        float valorfinal= Valordoproduto - valordodesconto;
        System.out.println("o valor do desconto é >>>: "+ valordodesconto );
        System.out.println("o valor do produto com desconto é: >>>>"+ valorfinal);
        input.close();
    }
    
}
