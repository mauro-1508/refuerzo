

package com.mycompany.refuerzo;
import java.util.Scanner;
        

public class Refuerzo {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.println("el primer numero es:");
        int n1 = sc.nextInt();
        System.out.println("el segundo numero es:");
       int n2 = sc.nextInt();
       
       if (n1 > n2){
           System.out.println("el primer numero es mayor");
       }if (n1 < n2){  
           System.out.println("el segundo numero es mayor");
       }else{
        System.out.println("los numeros son iguales");
       }
       
    }
}
