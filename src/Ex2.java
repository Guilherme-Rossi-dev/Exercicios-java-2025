package exercicios_java;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a distância percorrida (km): ");
        int distancia = sc.nextInt();

        System.out.print("Digite o total de combustível gasto (litros): ");
        int combustivel = sc.nextInt();

        double consumo = (double) distancia / combustivel;
        System.out.println("Média de consumo: " + consumo + " km/l");

        sc.close();
    }
}
