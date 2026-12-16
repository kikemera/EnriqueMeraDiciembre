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


        System.out.println("cuantos numeros quieres generar");

        if(arrayn[] > 15 || arrayn[] < 5){
            System.out.println("Vuelve a introducir otro numero");
        }
        for (int i = 5; i < 15; i++) {
            arrayn[i] = random.nextInt(100) + 1;
        }
        for (int i = 5; i < 15; i++) {
            arrayn[i] = sc.nextInt();
            if(arrayn[i] % 2 == 0){
                pares++;
            }else{
                impares++;
            }
        }
        mayor = arrayn[0];

        for (int i = 5; i < ; i++) {

        }



    }
}
