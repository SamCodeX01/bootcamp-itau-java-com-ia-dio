package org.example;

import java.time.Year;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

/*
* Escreva um código que receba o nome e o ano de nascimento de alguém e imprima na tela a seguinte mensagem:

"Olá 'Fulano' você tem 'X' anos"
*/
        Scanner scanner = new Scanner(System.in);

        System.out.print(" Digite o seu nome: ");
        String nome = scanner.next();

        System.out.print(" Digite o ano do seu nascimento: ");
        int anoNascimento = scanner.nextInt();

        int anoAtual = Year.now().getValue();

        int idade = anoAtual - anoNascimento;

        System.out.printf("Olá %s você tem %s anos", nome, idade);
        System.out.println("\n_______________________________________________");

/*
Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área e exiba na tela
fórmula: área=lado X lado
*/
        System.out.println(" ");

        System.out.print("Digite o primeiro lado do quadrado: ");
        int lado1 = scanner.nextInt();
        System.out.print("Digite o segundo lado do quadrado: ");
        int lado2 = scanner.nextInt();
        int areaQuadrado = lado1 * lado2;

        System.out.println("Area do quadrado: " + areaQuadrado);


        System.out.println("_______________________________________________");
/*
Escreva um código que receba a base e a altura de um retângulo, calcule sua área e exiba na tela
fórmula: área=base X altura
*/


        System.out.println(" ");

        System.out.print("Digite a base do triangulo: ");
        int base = scanner.nextInt();
        System.out.print("Digite a altura do triangulo: ");
        int altura = scanner.nextInt();
        int areaTriangulo = base * altura;

        System.out.println("Area do Triângulo: " + areaTriangulo);


        System.out.println("_______________________________________________");

/*Escreva um código que receba o nome e a idade de 2 pessoas e imprima a diferença de idade entre elas*/

        System.out.println(" ");

        scanner.nextLine();

        System.out.print("Digite o nome da primeira pessoa: ");
        String nome1 = scanner.nextLine();
        System.out.print("Digite a idade da segunda pessoa: ");
        int idade1 = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Digite o nome da segunda pessoa pessoa: ");
        String nome2 = scanner.nextLine();
        System.out.println("Digite a idade da segunda pessoa: ");
        int idade2 = scanner.nextInt();
        scanner.nextLine();

        // Math.abs() garante que a diferença seja positiva mesmo se a 2ª pessoa for mais velha, transforma qualquer número negativo em positivo e mantém os positivos como estão.
        int diferencaIdade = Math.abs(idade1 - idade2);

        System.out.println("O " + nome1 + " e o " + nome2 + ", possuem " + diferencaIdade + " anos de diferença de idade.");

    }
}


