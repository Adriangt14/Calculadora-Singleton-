
package calculadoratarea;

public class Calculadora {
private static Calculadora instancia;
private Calculadora() { 


}
public static Calculadora getInstance() {
if (instancia == null) {
instancia = new Calculadora();
        }
return instancia;
    }
    public double sumar(double Num1, double Num2) {
        return Num1 + Num2;
    }
    public double restar(double Num1, double Num2) {
        return Num1 - Num2;
    }
    public double multiplicar(double Num1, double Num2) {
        return Num1 * Num2;
    }
    public double dividir(double Num1, double Num2) {
        if (Num2 == 0) {
            throw new ArithmeticException("No es posible divir dentro de 0");
        }
        return Num1 / Num2;
    }
}


