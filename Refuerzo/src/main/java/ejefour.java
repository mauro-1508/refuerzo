
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */
public class ejefour {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("ingrese su primera nota:");
        int n1 = sc.nextInt();
        System.out.println("ingrese su segunda nota:");
        int n2 = sc.nextInt();
        System.out.println("ingrese su tercera nota:");
        int n3 = sc.nextInt();
                
        int total =(n1+n2+n3)/3; 
        System.out.println("su nota final es:" + total);
    }
}
