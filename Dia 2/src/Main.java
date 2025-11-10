import java.util.Arrays;
import java.util.Scanner;

//public class Main{
//    public static void main(String[] args) {
//        Scanner primeiroNumeroScanner = new Scanner(System.in);
//        System.out.print("Digite um Número: ");
//        double numero1 = primeiroNumeroScanner.nextDouble();
//        Scanner segundoNumeroScanner = new Scanner(System.in);
//        System.out.print("Digite outro Número: ");
//        double numero2 = segundoNumeroScanner.nextDouble();
//        System.out.println(numero1);
//        System.out.println(numero2);
//        double resultado = numero1 + numero2;
//        System.out.println("O resultado da Soma é: " + resultado);
//    }
//}

//public class Main{
//    public static void main(String[] args) {
//        String[] cars = {"BMW", "TESLA", "JEEP", "FIAT"};
//        System.out.println(Arrays.toString(cars));
//        System.out.println(cars[1]);
//    }
//}


// ARRAYS MULTIDIMENSIONAIS
//public class Main{
//    public static void main(String[] args) {
//        String[][] cars = {{"BMW", "TESLA"}, {"JEEP", "FIAT"}};
//        System.out.println(Arrays.deepToString(cars));
//    }
//}


// CONSTANTES
//public class Main {
//    public static void main(String[] args){
//        final double taxaJuros = 11.92; // "final" é uma constante
//        System.out.println(taxaJuros);
////        taxaJuros = 11.58;
////        System.out.println(taxaJuros);
//    }
//}


// OPERADORES
//public class Main {
//    public static void main(String[] args) {
//        int a = 4 + 2;
//        double b = (double) 4 / (double) 3; // tem que usar assim para divisões
//        System.out.println(a);
//        System.out.println(b);
//    }
//}


// ORDENS DOS OPERADORES
//public class Main {
//    public static void main(String[] args){
////        int a = 6 + 2 * 2;
//        int a = (6 + 2) * 2;
//        System.out.println(a);
//    }
//}


// CONVERTENDO STRING EM INTEGERS
//public class Main {
//    public static void main(String[] args){
//       String valorProduto = "10";
//       int valorTotal = Integer.parseInt(valorProduto) + 2;
//        System.out.println(valorTotal);
//        System.out.println(valorProduto);
//    }
//}


// CLASS MATH
//public class Main {
//    public static void main(String[] args){
////        double value = Math.round(10.2);
//        int value = (int)Math.round(Math.random() *100); // forma para fazer sorteiro com números inteiros
//        System.out.println(value);
//    }
//}


//PROJETO
public class Main {
    public static void main(String[] args) {
        int[] my_array1 = {
                1789, 2035, 1899, 1456, 2013,
                1458, 2458, 1254, 1472, 2365,
                1456, 2165, 1457, 2456};
        String[] my_array2 = {
                "Java",
                "Python",
                "PHP",
                "C#",
                "C Programming",
                "C++"
        }; //ARRAY 1
        System.out.println("Array 1 - Original: " + Arrays.toString(my_array1));
        Arrays.sort(my_array1);
        System.out.println("Array 1 - Original: " + Arrays.toString(my_array1));

        // ARRAY 2
        System.out.println("Array 2 - Original: " + Arrays.toString(my_array2));
        Arrays.sort(my_array2);
        System.out.println("Array 2 - Original: " + Arrays.toString(my_array2));
    }
}