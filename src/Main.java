import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Calculadora calculadora = new Calculadora();

    Scanner sc = new Scanner(System.in);
    System.out.println("Introduce el primer número a sumar: ");
    int num1 = sc.nextInt();
    System.out.println("Introduce el segundo número a sumar: ");
    int num2 = sc.nextInt();

    System.out.println(calculadora.sumar(num1,num2));

    System.out.println("Introduce el primer número a dividir: ");
    int num3 = sc.nextInt();
    int num4 = sc.nextInt();

    System.out.println(calculadora.dividir(num3,num4));
    }
}