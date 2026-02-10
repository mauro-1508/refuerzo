
import java.util.Random;
import java.util.Scanner;

public class ejefourteen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int[] numeros = new int[10];
        
        for (int i = 0; i < 10; i++) {
            numeros[i] = random.nextInt(100) + 1;  
        }

        System.out.print("arreglo generado");
        for (int num : numeros) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("Ingresa el valor que quiere buscar");
        int valorBuscado = sc.nextInt();

        boolean encontrado = false;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == valorBuscado) {
                encontrado = true;
                break; 
            }
        }

        if (encontrado) {
            System.out.println("el valor" + valorBuscado + "esta en el arreglo.");
        } else {
            System.out.println("El valor " + valorBuscado + " no esta en el arreglo.");
        }
    }
}

