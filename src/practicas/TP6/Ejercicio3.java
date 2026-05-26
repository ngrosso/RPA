package TP6;

import java.util.Scanner;

public class Ejercicio3 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Ingrese nombre del alumno: ");
    String nombre = sc.nextLine();
    System.out.print("Ingrese apellido del alumno: ");
    String apellido = sc.nextLine();
    System.out.print("Ingrese nota del primer parcial: ");
    int nota1p = sc.nextInt();
    System.out.print("Ingrese nota del segundo parcial: ");
    int nota2p = sc.nextInt();
    sc.close();
    double promedio = (nota1p + nota2p)/2;

    if(promedio >= 80){
      System.out.println("El alumno "+nombre+" "+apellido+" promocionó con una nota de "+promedio );
    }else{
      System.out.println("El alumno "+nombre+" "+apellido+" NO promocionó y aprobo con una nota de "+promedio );
    }
  }
  
}
