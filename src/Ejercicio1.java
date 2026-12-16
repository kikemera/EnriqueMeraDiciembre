import java.util.Random;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arrayn = new int[5-15];
        Random random = new Random();
        int pares = 0;
        int impares = 0;
        int mayor;
        int numeros;
        int media;
        int suma;



        System.out.println("cuantos numeros quieres generar");
        numeros = sc.nextInt();

        for (int i = 5; i < 15; i++) {
            arrayn[i] = random.nextInt(100) + 1;
            while(arrayn[i] > 15 || arrayn[i] < 5){
                System.out.println("Vuelve a introducir otro numero");
            }
        }
        for (int i = 5; i < 15; i++) {
            arrayn[i] = sc.nextInt();
            if(arrayn[i] % 2 == 0){
                pares++;
                System.out.println(" pares " + pares);
                pares = sc.nextInt();
            }else{
                impares++;
                System.out.println(" impares: " + impares);
                impares = sc.nextInt();
            }
        }
        mayor = arrayn[0];

        for (int i = 5; i < 15; i++) {
            if(arrayn[i] > mayor){
                System.out.println(" mayor: " + mayor);
                mayor = sc.nextInt();
            }else{
                System.out.println("menor:");
            }

        }

        for (int i = 5; i < 15; i++) {
            suma = numeros + arrayn[i];
            media = suma / arrayn[i];
            System.out.println(" media " + media);
            media = sc.nextInt();


        }



    }
}
