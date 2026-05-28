import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
        Debe de solicitar por teclado dos datos:
            -la matricula
            - el tipo de estacionamiento

        Los tipos son:
            - Por hora: 3 euros por hora
            - Media Jornada: 15 euros y 5% descuento
            - Jornada Completa: 30 euros y 10% descuento

        Debe calcular el monto a apagar para cada cliente en funcion del
        tipo de estacionamiento seleccionado. la carga de datos parara
        cuando se escriba la palabra fin.

        Mostrar en pantalla:
            -La cantidad total de estacionamientos por hora
            -La cantidad total de estacionamientos de media jornada
            -La contidad total de estacionamientos de jornada comppleta
            -La suma total de ingresos en euros que hubo durante el dia
        * */

        // variables /////////////////////////////////////////////////////////////////////////////////
        int totalEstacionamientoPorHora=0, totalEstacionamientoMediaJornada=0, totalEstacionamientoJornadaCompleta=0;
        double ingresosTotales=0.0, importePorHora=0.0,importeMediaJornada=0.0,importeJornadaCompleta=0.0,horas=0.0,
                precioHora=3.0, precioMediaJornada=15.0, precioJornadaCompleta=30.0,descuentoMediaJornada=5.0,
                descuentoJornadaCompleta=10.0;
        String matricula,tipoEstacionamiento;
        Scanner teclado = new Scanner(System.in);
        Scanner tecladoHoras = new Scanner(System.in);
        ///////////////////////////////////////////////////////////////////////////////////////////////
        do{
                System.out.println("****** ESTACIONAMIENTO ******");
                System.out.println("Igrese la matricula del coche:");
                matricula = teclado.nextLine();
                if(!matricula.equalsIgnoreCase("fin")) {
                    System.out.println("Igrese el tipo de estacionamiento: (1, 2 0 3)");
                    opciones();
                    tipoEstacionamiento = teclado.nextLine();
                    if (tipoEstacionamiento.equalsIgnoreCase("1")) {
                        System.out.println("Escriba el numero de horas que has estado en el establecimiento:");
                        horas = tecladoHoras.nextDouble();
                        importePorHora = importePorHora + (precioHora*horas);
                        totalEstacionamientoPorHora++;
                    } else if (tipoEstacionamiento.equalsIgnoreCase("2")) {
                        System.out.println("*** MEDIA JORNADA ***");
                        importeMediaJornada = importeMediaJornada + ((precioMediaJornada)-((precioMediaJornada/descuentoMediaJornada)/100));
                        totalEstacionamientoMediaJornada++;
                    } else if (tipoEstacionamiento.equalsIgnoreCase("3")) {
                        System.out.println("*** JORNADA COMPLETA ***");
                        importeJornadaCompleta = importeMediaJornada + ((precioJornadaCompleta)-((precioJornadaCompleta/descuentoJornadaCompleta)/100));
                        totalEstacionamientoJornadaCompleta++;
                    } else {
                        System.out.println("Opción invalida. Las opciones son:");
                        opciones();
                    }
                }
        }while (!matricula.equalsIgnoreCase("fin"));

        ingresosTotales = importePorHora + importeMediaJornada + importeJornadaCompleta;
        System.out.println("****** RESUMEN DEL DIA ******");
        System.out.println("La cantidad total de estacionamientos por hora: " + totalEstacionamientoPorHora);
        System.out.println("La cantidad total de estacionamientos de media jornada: " + totalEstacionamientoMediaJornada);
        System.out.println("La contidad total de estacionamientos de jornada comppleta: " + totalEstacionamientoJornadaCompleta);
        System.out.println("La suma total de ingresos en euros que hubo durante el dia: "+ ingresosTotales);
        System.out.println("*****************************");

    }

    public static void opciones(){
        System.out.println("1 - Estacionamiento por hora (3 E por hora).");
        System.out.println("2 - Estacionamiento Media Jornada (15 E y 5% de descuento).");
        System.out.println("3 - Estacionamiento Jornada Completa (30 E y 10% de descuento).");
    }
}