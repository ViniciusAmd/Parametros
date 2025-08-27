import java.util.Scanner;
public class Parametros {

    public static int somar (int num1, int num2) {
        return num1 + num2;
    }

    public static boolean validar (int numero) {
        return numero > 0;
    }
    public static void main (String [] args) {
        
        Scanner entrada = new Scanner (System.in);

        System.out.print("Digite o primeiro numero: ");
        int numero1 = entrada.nextInt();

        System.out.print("Digite o segundo numero: ");
        int numero2 = entrada.nextInt();

        int resultado = somar (numero1, numero2);
        System.out.println("Resultado: " + resultado);

        boolean positivo1 = validar(numero1);
        boolean positivo2 = validar(numero2);

        System.out.println(numero1 + " e positivo? " + positivo1);
        System.out.println(numero2 + " e positivo? " + positivo2);

        entrada.close();
    }
} 
