public class Calculadora {

    public double suma(double a, double b) {
        return a + b;
    }

    public double resta(double a, double b) {
        return a - b;
    }

    public double multiplicacion(double a, double b) {
        return a * b;
    }

    public double division(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division por cero no permitida");
        }
        return a / b;
    }

    public double raizCuadrada(double n) {
        if (n < 0) {
            throw new IllegalArgumentException("No se puede calcular la raiz cuadrada de un numero negativo");
        }
        if (n == 0) return 0;

        double estimacion = n / 2.0;
        double anterior;

        do {
            anterior = estimacion;
            estimacion = division(suma(anterior, division(n, anterior)), 2.0);
        } while (Math.abs(estimacion - anterior) > 1e-6);

        return estimacion;
    }

    public double exponencial(double x) {
        if (x < 0) {
            return division(1.0, exponencial(-x));
        }

        double suma = 1.0;
        double termino = 1.0;
        int n = 1;

        do {
            termino = multiplicacion(termino, division(x, n));
            suma = suma(suma, termino);
            n++;
        } while (termino > 1e-7 && n < 100);

        return suma;
    }

    public static void main(String[] args) {
        Calculadora c = new Calculadora();
        System.out.println("Suma 2+3: " + c.suma(2, 3));
        System.out.println("Raiz de 2: " + c.raizCuadrada(2));
        System.out.println("e^1: " + c.exponencial(1));
    }
}