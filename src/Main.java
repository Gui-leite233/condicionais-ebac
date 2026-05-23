import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int numero1, numero2;

        Scanner in = new Scanner(System.in);
        System.out.println("Digite o primeiro numero: ");
        numero1 = in.nextInt();

        System.out.println("Agora o segundo numero: ");
        numero2 = in.nextInt();

        if(numero1 == numero2){
            System.out.println("Os números são iguais!");
        } else{
            int resultado = numero1 > numero2 ? numero1 : numero2;
            System.out.println("O maior número é: " + resultado);
        }
    }
}