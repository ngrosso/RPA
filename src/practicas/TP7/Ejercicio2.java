package TP7;

import java.util.Scanner;

public class Ejercicio2 {

  public static void main(String[] args) {
    int edad, promedio;
    Scanner sc = new Scanner(System.in);

    System.out.print("Ingrese edad del postulante: ");
    edad = sc.nextInt();
    System.out.print("Ingrese promedio del postulante: ");
    promedio = sc.nextInt();

    if (edad >= 18) {
      if (promedio >= 80) {
        System.out.println("Admitido para la beca");
      } else {
        System.out.println("Queda en lista de espera para beca");
      }
    } else {
      if (promedio >= 90) {
        System.out.println("Admitido condicional para la beca");
      } else {
        System.out.println("Rechazado para la beca");
      }
    }
    sc.close();
  }
}
