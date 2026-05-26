package TP6;

import java.util.Scanner;

public class Ejercicio1 {
  public static void main(String[] args) {
    int maxTemp = 75;
    Scanner sc = new Scanner(System.in);
    System.out.print("Ingrese temperatura: ");
    int temp = sc.nextInt();
    sc.close();
    if(temp > maxTemp) System.out.println("##### Temperatura maxima alcanzada #####");
  }
  
}
