import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double notasAlumno[][] = new double[2][3];
        double notasMedia[] = new double[2];
        double media;
        Scanner teclado = new Scanner(System.in);

        for (int f = 0; f < notasAlumno.length; f++) {
            for (int c = 0; c < notasAlumno[0].length; c++) {
                System.out.println("Escribe la nota para el alumno "+ (f+1) + ". Nota "+(c+1)+"⚬ trimestre:");
                notasAlumno[f][c] = teclado.nextDouble();
            }
        }

        for(int f=0;f<notasAlumno.length;f++){
            media = 0.0;
            for(int c=0;c<notasAlumno[0].length;c++){
                media = media + notasAlumno[f][c];
            }
            notasMedia[f] = media/notasAlumno[0].length;
        }

        System.out.println("****** NOTAS ALUMNOS ******");
        for (int f = 0; f < notasAlumno.length; f++) {
            System.out.println("======================================================================================");
            for (int c = 0; c < notasAlumno[0].length; c++) {
                System.out.println("La notas del "+(f+1)+ "⚬ Alumno del "+ (c+1) +"⚬ trimestre: " + notasAlumno[f][c]);
            }
            System.out.println("______________________________________________________________________________________");
            System.out.println("Nota Media: " + notasMedia[f]);
            System.out.println("======================================================================================");
        }
    }
}