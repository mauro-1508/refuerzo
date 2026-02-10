/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Asus
 */
public class thirteen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        
        int mayor = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int suma = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingresa el numero" + (i + 1));
            numeros[i] = sc.nextInt();
            suma += numeros[i]; 

            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        double promedio = suma / 10;

        System.out.println("promedio:" + promedio);
        System.out.println("numero mayor:" + mayor);
        System.out.println("numero menor:" + menor);
    }
    
}
