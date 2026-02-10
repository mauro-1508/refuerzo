import java.util.Scanner;

public class ejeneight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingresa monto de compra:");
        int monto = sc.nextInt();
        
        if(monto>=100){
        double des = 0.1;
        double totalDes = monto * des;
        double total = monto - totalDes;
            System.out.println("aplicando el bono su compra queda en:" + total); 
    }else{
            System.out.println("su compra no llevara descuento por ser menos de 100,total a pagar es:" + monto);
        }
    }
}
