/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;

public class ejeneiven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("ingrese un numero:");
        int num = sc.nextInt();
        
        for(int i=1; i<=10; i++){
        int total = num * i;
            System.out.println(num + " x " + i + " = " + total);
        }
    }
}
