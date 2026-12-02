package platzi.play.util;

import platzi.play.contenido.Genero;

import java.util.Scanner;

public class ScanenerUtils {

    public static final Scanner SCANNER = new Scanner(System.in);

    public static String capturarTexto (String mensaje) {
        System.out.println(mensaje + ": ");
        return SCANNER.nextLine();
    }

    public static int capturarEntero (String mensaje) {
        System.out.println(mensaje + ": ");

        while (!SCANNER.hasNextInt()) {
            System.out.println("Dato no aceptado. " + mensaje + ": ");
            SCANNER.next();
        }

        int dato = SCANNER.nextInt();
        SCANNER.nextLine(); //este comando desprecia el enter
        return dato;
    }

    public static double capturarDecimal(String mensaje) {
        System.out.println(mensaje + ": ");

        while (true) {
            String entrada = SCANNER.next().replace(',', '.');
            SCANNER.nextLine();

            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Dato no aceptado. " + mensaje + ": ");
            }
        }
    }


    public static Genero capturarGenero (String mensaje) {
        while (true) {
            System.out.println(mensaje +  "... Opciones: ");
            for (Genero genero: Genero.values()){
                System.out.println("-" + genero.name());
            }

            System.out.println("cual quieres?");
            String entrada = SCANNER.nextLine();
            try {
                return Genero.valueOf(entrada.toUpperCase());
            }catch (IllegalArgumentException e){
                System.out.println("Dato no aceptado. " + mensaje + ": " + e.getLocalizedMessage());
            }
        }

    }
}
