package TP4;

import java.util.Scanner;

public class Ejercicio4 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Ingrese minutos estudiados: ");
    int minutos = sc.nextInt();
    sc.close();
    int horas = minutos / 60;
    int minutosRestantes = minutos % 60;
    System.out.println("Estudiaste por "+horas+" horas y "+minutosRestantes+" minutos.");
  }
}
