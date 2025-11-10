import javax.swing.*;
import java.util.Scanner;

////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    public static void main(String[] args) {
//        int minhaIdade = 42;
//        String firstName = "José" + "\nNeto";
//        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
//        // to see how IntelliJ IDEA suggests fixing it.
//        System.out.println("minha idade é: "+ minhaIdade);
//        System.out.println(firstName);
//        System.out.printf("Hello and welcome zeneto!");
//
//    }
//}

//public class Main {
//    public static void main(String[] args) {
//        Scanner idadeScanner = new Scanner(System.in);
//        System.out.println("Digite sua idade: ");
//        byte idadeCliente = idadeScanner.nextByte();
//        System.out.println("A idade do cliente é: " + idadeCliente);
//
//    }
//}

// PRIMEIRO PROJETO - SOMA DE DOIS NÚMEROS

//public class Main{
//    public static void main(String[] args) {
//        Scanner primeiroNumeroScanner = new Scanner(System.in);
//        System.out.print("Digite um Número: ");
//        int numero1 = primeiroNumeroScanner.nextInt();
//        Scanner segundoNumeroScanner = new Scanner(System.in);
//        System.out.print("Digite outro Número: ");
//        int numero2 = segundoNumeroScanner.nextInt();
//        System.out.println(numero1);
//        System.out.println(numero2);
//        int resultado = numero1 + numero2;
//        System.out.println("O resultado da Soma é: " + resultado);
//    }
//}

//Uso da Variavel Float
public class Main{
    public static void main(String[] args) {
        Scanner primeiroNumeroScanner = new Scanner(System.in);
        System.out.print("Digite um Número: ");
        double numero1 = primeiroNumeroScanner.nextDouble();
        Scanner segundoNumeroScanner = new Scanner(System.in);
        System.out.print("Digite outro Número: ");
        double numero2 = segundoNumeroScanner.nextDouble();
        System.out.println(numero1);
        System.out.println(numero2);
        double resultado = numero1 + numero2;
        System.out.println("O resultado da Soma é: " + resultado);
    }
}