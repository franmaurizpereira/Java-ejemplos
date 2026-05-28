import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        // Variables
        int PRECIO_PAQUETE = 5;
        int cantidad;
        double monto;
        String menssage;
        Scanner teclado = new Scanner(System.in);

        System.out.println("****** Merceria al por mayor ******");
        System.out.println("Escriba la cantidad de paquetes que va a pedir:");
        cantidad = teclado.nextInt();

        // Si <5 paquetes no se vende
        // si >5 y <=15 el precio de envio es de 20 euros
        // si >15 el precio de envio es gratis

        if (cantidad < 5) {
            menssage = "Con esta cantidad no se envian paquetes al por mayor";
            monto = 0.0;
        }else if(cantidad >= 5 && cantidad <= 15){
            menssage = "El precio de envio es de 20 euros";
            monto = (PRECIO_PAQUETE * cantidad)+20.0;
        }else{
            menssage = "El precio de envio es gratuito";
            monto = PRECIO_PAQUETE * cantidad;
        }

        if (monto < 100) {
            System.out.println("No hay promociones para un monto de "+ monto + " Euros. Para poder entrar en una promoción necesita " + (100-monto) + " Euros más" );
        }else if(monto >= 100 && monto < 300){
            System.out.println("Posee un descuento del 5% sobre el total del monto que es "+ monto+". El nuevo monto con descuento es " + ((monto-(5*monto)/100)));
        }else{
            System.out.println("Posee un descuento del 10% sobre el total del monto que es "+ monto+". El nuevo monto con descuento es " + ((monto-(10*monto)/100)));
        }

        System.out.println(menssage);
    }
