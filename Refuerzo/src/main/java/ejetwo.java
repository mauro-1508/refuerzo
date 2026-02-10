/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */
import java.util.Scanner;
public class ejetwo {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        
        System.out.println("ingrese la base del rectangulo");
        int b = sc.nextInt();
        System.out.println("ingrese la altura del rectangulo");
        int h = sc.nextInt();
        
        int a = b * h;
        System.out.println("su salario semanal es de:" + a);
        
        int p = a + b + h;
        System.out.println("el pereimetro en tal:" + p);
    }
}
