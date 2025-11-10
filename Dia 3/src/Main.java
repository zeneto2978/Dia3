// FORMATANDO NÚMEROS EM JAVA

import java.text.NumberFormat;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    public static void main(String[] args) {
//        NumberFormat pound = NumberFormat.getCurrencyInstance();
//
//        String productValue = pound.format(120.80);
//        System.out.println(productValue);
//    }
//}


// OPERADORES DE COMPARACAO
//public class Main{
//    public static void main(String[] args) {
//        int a = 4;
//        int b = 3;
//
////        System.out.println(a == b); // IGUAL
////        System.out.println(a != b); // DIFERENTE
////        System.out.println(a > b); // MAIOR
////        System.out.println(a < b); // MENOR
////        System.out.println(a >= b); // MAIOR OU IGUAL
//        System.out.println(a <= b); // MENOR OU IGUAL
//    }
//}


// OPERADOR LÓGICO AND

//public class Main{
//    public static void main(String[] args) {
//        // priceProduct = $20
//        // Comprar somente entre $10 e $10
//
//        int priceProduct = 9;
//        boolean buy = priceProduct >= 10 && priceProduct <= 15;
//        System.out.println(buy);
//    }
//}


// OPERADOR LÓGICO OR

//public class Main{
//    public static void main(String[] args) {
//        boolean temEmprego = true;
//
//        boolean temEmpresa = false;
//
//        boolean tem50k = false;
//
//        boolean podeFinanciar = (temEmprego || temEmpresa) && tem50k;
//
//        System.out.println(podeFinanciar);
//    }
//}


// OPERADORES IF e ELSE
//public class Main{
//    public static void main(String[] args) {
//        int valorCarro = 87000;
//
//        if(valorCarro > 100_000)
//            System.out.println("Nao comprar. Acima da tabela");
//
//        else if (valorCarro >= 90_000 && valorCarro <= 100_000)
//            System.out.println("Comprar o carro");
//
//        else
//            System.out.println("Nao comprar. VAlor acima da tabela");
//    }
//}



// Operadores Ternários

public class Main{
    public static void main(String[] args) {

        int ingresso = 900;
        String terAcesso = ingresso >= 500 ? "VIP" : "Pista";
        // ? Operador ternário (if)... : Operador ternário (else)
        System.out.println(terAcesso);

    }
}

