package exercicios_java;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite quantos anos você fuma: ");
        int anos = sc.nextInt();

        System.out.print("Digite quantos cigarros fuma por dia: ");
        int cigarrosPorDia = sc.nextInt();

        System.out.print("Digite o preço da carteira: ");
        double precoCarteira = sc.nextDouble();

        int totalCigarros = anos * 365 * cigarrosPorDia;
        double carteiras = (double) totalCigarros / 20;
        double gasto = carteiras * precoCarteira;

        System.out.println("Total gasto com cigarros: R$ " + gasto);

        sc.close();
    }
}
