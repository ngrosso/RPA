package TP5;

import java.util.Scanner;

public class Ejercicio3 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Ingrese la cantidad de pisos que tendra el edificio: ");
    int cantPisos = sc.nextInt();
    sc.close();
    int areaBase = 6 * 6;
    double areaTecho = (6 * 4) / 2;
    int areaPisos = calcularAreaPisos(cantPisos);
    double areaTotal = areaBase + areaPisos + areaTecho;
    System.out.println("El area total del edificio es de: "+areaTotal+"m²");


  }
  static int calcularAreaPisos(int cantPisos){
    int areaUnPiso = 6 * 7;
    int areaPisos = areaUnPiso * cantPisos;
    return areaPisos;
  }
}
