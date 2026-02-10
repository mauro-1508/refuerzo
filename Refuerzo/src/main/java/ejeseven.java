
import java.util.Scanner;
/**
 *
 * @author Asus
 */
public class ejeseven {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            
            System.out.println("ingrese el primer numero:");
            int num1 = sc.nextInt();
            System.out.println("ingrese el segundo numero:");
            int num2 = sc.nextInt();
            System.out.println("ingrese el tercer numero");
            int num3 = sc.nextInt();
            
            if(num1>num2 && num1>num3){
                System.out.println("el numero mayor es:" + num1);}
            if(num2>num1 && num2>num3 ){
                System.out.println("el numero mayor es:" + num2);
            }else {
                System.out.println("el mayor es:" + num3);
            }
    }
}
