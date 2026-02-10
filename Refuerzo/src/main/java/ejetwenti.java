import java.util.Scanner;

public class ejetwenti {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.print("cuantos números desea ingresa");
        int cantidad = sc.nextInt();

        int[] num = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese un número: ");
            num[i] = sc.nextInt();
        }

        int mayor = num[0];
        int menor = num[0];

        for (int i = 1; i < cantidad; i++) {
            if (num[i] > mayor) {
                mayor = num[i];
            }
            if (num[i] < menor) {
                menor = num[i];
            }
        }

        System.out.println("numero mayor es: " + mayor);
        System.out.println("numero menor es: " + menor);
    }
}

