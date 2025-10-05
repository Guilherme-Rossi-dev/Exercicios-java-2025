package exercicios_java;

import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = sc.nextLine();

        double soma = 0;
        for (int i = 1; i <= 3; i++) {
            System.out.print("Digite a " + i + "ª nota: ");
            soma += sc.nextDouble();
        }

        double media = soma / 3;
        System.out.println("Aluno: " + nome + " - Média: " + media);

        if (media >= 7) {
            System.out.println("Aprovado!");
        } else if (media >= 5) {
            System.out.println("Em exame!");
        } else {
            System.out.println("Reprovado!");
        }

        sc.close();
    }
}
