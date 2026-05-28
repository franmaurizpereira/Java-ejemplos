import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Declaración variables
        String nombre,apellido;
        int edad;
        try (Scanner teclado = new Scanner(System.in)) {
            System.out.println("Escriba su Nombre:");
            nombre = teclado.nextLine();
            System.out.println("Escriba su Apellido:");
            apellido = teclado.nextLine();
            System.out.println("Escriba su Edad:");
            edad = teclado.nextInt();
        }
        System.out.println("Su nombre es: " + nombre + " " +apellido);
        System.out.println("Su edad es: " + edad);
    }
}