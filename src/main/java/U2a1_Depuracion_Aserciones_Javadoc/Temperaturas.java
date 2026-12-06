package U2a1_Depuracion_Aserciones_Javadoc;


import java.util.Scanner;
/**
 * Registro de las temperaturas máximas de una semana.
 */
public class Temperaturas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        assert esHelada(0):"0º Grados es una helada";
        assert calcularMedia(10, 7) > 1.4 && calcularMedia(10, 7) < 1.5 : "El calculo de la media tiene que tener decimales";
        assert nombreDia(3).equals("miércoles"):"el dia 3 es mércoles";

        int suma = 0;
        int maxima = -30;
        /**
         * la maxima al ser 0 grados no admitia los valores cercanos a 0 como temperatura maxima
         * y devolvia 0 º
         * */
        int diaMaxima = 0;
        int heladas = 0;
        for (int dia = 1; dia <= 7; dia++) {
            int temp = leerEntero(sc, "Temperatura del " + nombreDia(dia) + ": ", -30, 50);
            suma += temp;
            if (temp > maxima) {
                maxima = temp;
                diaMaxima = dia;
            }
            /**
             * la variable diaMaxima que estaba fuera del if no almacenaba el de la temperatura maxima correspondiente*/
            if (esHelada(temp)) {
                heladas++;
            }
        }


        double media = calcularMedia(suma, 7);
        System.out.printf("Media de la semana: %.1f ºC%n", media);
        System.out.println("Máxima: " + maxima + " ºC (" + nombreDia(diaMaxima) + ")");
        System.out.println("Días de helada: " + heladas);
    }
    public static String nombreDia(int dia) {
        String nombre;
        switch (dia) {
            case 1:
                nombre = "lunes";
                break;
            case 2:
                nombre = "martes";
                break;
            case 3:
                nombre = "miércoles";
                break;
                /**
                    en este case faltaba el break que hacia que el jueves se asignara dos veces
                 * */
            case 4:
                nombre = "jueves";
                break;
            case 5:
                nombre = "viernes";
                break;
            case 6:
                nombre = "sábado";
                break;
            case 7:
                nombre = "domingo";
                break;
            default:
                nombre = "desconocido";
                break;
        }
        return nombre;
    }


    public static boolean esHelada(int temp) {
        return temp <= 0;
        /**
         * al ser temp<0 no contaba 0 como helada al poner que es menor o igual a 0 ya lo cuenta
         * */

    }
    public static double calcularMedia(int suma, int dias) {
        double media = (double)(suma) / dias;


        return media;
    }

    public static int leerEntero(Scanner sc, String mensaje, int min, int max) {
        int valor = min - 1;
        do {
            System.out.print(mensaje);
            try {
                valor = Integer.parseInt(sc.nextLine().trim());
                if (valor < min || valor > max) {
                    System.out.println("Debe estar entre " + min + " y " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("No es un número entero");
                valor = min - 1;
            }
        } while (valor < min || valor > max);
        return valor;
    }
}
