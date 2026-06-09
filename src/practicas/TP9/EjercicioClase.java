package TP9;

import java.util.Scanner;

public class EjercicioClase {

  /*
   * Consigna:
   * De lunes a viernes se registra la temperatura ambiente dentro de un aula (5
   * mediciones en total)
   * Diseñar un programa que permita ingresar estas 5 temperaturas y al finalizar
   * muestr:
   * - Cuantos dias hizo frio (temp<15, contador)
   * - El promedio de temperatura de la semana (Acumulador)
   * - La temperatura mas baja registrada (minimo)
   * - La temperatura mas alta registrada (maximo)
   */
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int diasFrios = 0;
    Double promedio = 0.0, temp = 0.0, maximo = 0.0, minimo = 0.0;

    for (int i = 1; i <= 5; i++) {
      System.out.println("Ingrese temperatura del " + obtenerDia(i) + ":");
      temp = sc.nextDouble();

      // Cuantos dias hizo frio
      if (temp < 15) {
        diasFrios++;
      }

      // Sumatoria para el promedio
      promedio += temp;
      if (i == 1) { // Primer dia
        minimo = temp;
        maximo = temp;
      } else { // Resto de los dias
        // Temperatura mas baja
        if (temp < minimo)
          minimo = temp;

        // Temperatura mas alta
        if (temp > maximo)
          maximo = temp;
      }

    }

    sc.close();

    promedio = promedio / 5;

    System.out.println("50");
    System.out.println("Hicieron " + diasFrios + " dias frios");
    System.out.println("El promedio de temperatura fue: " + promedio);
    System.out.println("La temperatura mas baja fue: " + minimo);
    System.out.println("La temperatura mas alta fue: " + maximo);
  }

  public static String obtenerDia(int nroDia) {

    String dia = "Error";

    switch (nroDia) {
      case 1:
        dia = "Lunes";
        break;
      case 2:
        dia = "Martes";
        break;
      case 3:
        dia = "Miercoles";
        break;
      case 4:
        dia = "Jueves";
        break;
      case 5:
        dia = "Viernes";
        break;
    }

    return dia;
  }

}
