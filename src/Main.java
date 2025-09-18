import util.CurrencyConverter;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("What is the dollar price? ");
        double price = sc.nextDouble();
        System.out.println("How manny dollars will be bougth? ");
        double dolar = sc.nextDouble();

        System.out.println(CurrencyConverter.somarDolar(price, dolar));
    }
}