/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Asus
 */
public class ejeten {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese su numero:");
        int n = sc.nextInt();
        
        int s = 0;
        for(int i = 1; i<=n; i++){
             s +=i;
        }
        
        System.out.println("la suma fue de:" + s);
        
    }
}
