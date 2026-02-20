
package calculadoratarea;
import java.util.Scanner;

public class Calculadoratarea {
    public static void main(String[] args) {
        Scanner Numero = new Scanner(System.in);
        Calculadora Calcular = Calculadora.getInstance();
        System.out.println("");
        System.out.println("Ingrese Numero: ");
        double Num1 = Numero.nextDouble();
        System.out.println("Ingrese Numero: ");
        double Num2 = Numero.nextDouble();
        System.out.println("");
        
        System.out.println("Suma: " + Calcular.sumar(Num1, Num2));
        System.out.println("Resta: " + Calcular.restar(Num1, Num2));
        System.out.println("Multiplicacion: " + Calcular.multiplicar(Num1, Num2));
        if (Num2 == 0) {
            System.out.println("Division: No se puede dividir entre 0");
        } else {
            System.out.println("Division: " + Calcular.dividir(Num1, Num2));
        }

        Numero.close();
    }
}

