import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //ejercicio_1_35();
        //ejercicio_limite_numerico();
        //ejercicio_200_250();
        //ejercicio_cuenta_atras();
        ejercicio_centinela();
    }

    public static void ejercicio_1_35(){
        for(int contador=0;contador<35;contador++){
            System.out.println("Número " + (contador+1));
        }
    }

    public static void ejercicio_limite_numerico(){
        Scanner teclado = new Scanner(System.in);
        int limite = 0;
        System.out.println("Escribe el limite del número: ");
        limite = teclado.nextInt();
        for(int contador=0;contador<limite;contador++){
            System.out.println("Número " + (contador+1));
        }
    }

    public static void ejercicio_200_250(){
        for(int contador=200;contador<251;contador+=2){
            System.out.println("Número " + (contador));
        }
    }

    public static void ejercicio_cuenta_atras(){
        for(int contador=10;contador>0;contador--){
            System.out.println("Número " + (contador));
        }
    }

    public static void ejercicio_centinela() {
        Scanner teclado = new Scanner(System.in);
        String palabra;
        System.out.println("Escriba una palabra(para acabar el bucle escriba 'salir')");
        palabra = teclado.nextLine();
        while(!palabra.equalsIgnoreCase("salir")){
            System.out.println("-----------------------------------");
            System.out.println("Palabra escrita: " + palabra);
            System.out.println("-----------------------------------");
            System.out.println("Escriba una palabra(para acabar el bucle escriba 'salir')");
            palabra = teclado.next();
        }
        System.out.println("-----------------------------------");
        System.out.println("Salir del bucle");
        System.out.println("-----------------------------------");
    }
}

