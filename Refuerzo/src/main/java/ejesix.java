/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Asus
 */
public class ejesix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("tu nota es:");
        double nota = sc.nextDouble();
        
        if(nota <= 6.0){
            System.out.println("el estudiante aprueba la materia");
        }else{
            System.out.println("el estudinte perdio");
        }
       
    }
}
