
import java.util.Scanner;

public class ejeone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("ingrese las horas que trabajo en la semana");
        int h = sc.nextInt();
        System.out.println("ingrese el pago por hora");
        int p = sc.nextInt();
        
        double total = h * p;
        System.out.println("su salario semanal es de:" + total);
    }
}
