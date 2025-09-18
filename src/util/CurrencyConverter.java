package util;

public class CurrencyConverter {

    public static final double IOF = 1.06;

    public static double somarDolar(double price, double dolar){
        return IOF * (price * dolar);
    }
}
