public class Calculadora {

    public double sumar(int x, int y) {
        return x + y;
    }

    public double restar(int x, int y) {
        return x - y;
    }

    public double multiplicar(int x, int y) {
        return x * y;
    }

    public double dividir(int x, int y) {
        if (y == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        }
        return (double) x / y;
    }
}
