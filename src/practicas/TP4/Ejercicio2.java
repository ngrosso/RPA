package TP4;

import java.util.Scanner;

public class Ejercicio2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    // Ejercicio a)
    int varAux;
    System.out.print("Ingrese valor para A: ");
    int varA = sc.nextInt();
    System.out.print("Ingrese valor para B: ");
    int varB = sc.nextInt();
    System.out.print("Ingrese valor para C: ");
    int varC = sc.nextInt();

    System.out.println("Antes del intercambio los valores son: A = "+varA+" | B = "+varB+" | C = "+varC);
    varAux = varA;
    varA = varB;
    varB = varC;
    varC = varAux;

    System.out.println("Luego del intercambio los valores son: A = "+varA+" | B = "+varB+" | C = "+varC);
    
    System.out.println("");
    //Ejercicio b)
    System.out.print("Ingrese valor de X: ");
    int valX = sc.nextInt();
    System.out.print("Ingrese valor de Y: ");
    int valY = sc.nextInt();

    System.out.println("Antes del intercambio los valores son: X = "+valX+" | Y = "+valY);
    valX = valX+valY;
    valY = valX-valY;
    valX = valX-valY;
    System.out.println("Luego del intercambio los valores son: X = "+valX+" | Y = "+valY);
    sc.close();
  }
}
