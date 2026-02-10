/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Asus
 */
public class ejeeleven {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

        System.out.print("Cuantos numeros desea ingresar");
        int can = scanner.nextInt();

        int mayor = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        for (int i = 0; i < can; i++) {
            System.out.print("Ingrese un numero:");
            int n = scanner.nextInt();

            if (n > mayor) {
                mayor = n;
            }
            if (n < menor) {
                menor = n;
            }
        }

        System.out.println("el numero mayor es : " + mayor);
        System.out.println("el numero menor es: " + menor);
    }
        
    }
