import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int numeros [] = new int [8];
        Scanner teclado = new Scanner(System.in);

        System.out.println("Escribe "+ numeros.length +" valores que queires guardar:");
        for (int i=0;i<numeros.length;i++){
            numeros[i]=teclado.nextInt();
        }
        System.out.println("=================================================================");

        for (int contador=0;contador<numeros.length;contador++){
            System.out.println(numeros[contador]);
        }
    }
}
