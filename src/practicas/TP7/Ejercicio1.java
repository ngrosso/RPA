package TP7;

import java.util.Scanner;

public class Ejercicio1 {

  public static void main(String[] args) {
    int numero;
    Scanner sc = new Scanner(System.in);
    System.out.print("Ingresar un numero:");
    numero = sc.nextInt();
    if(numero == 0){
      System.out.println("El numero es cero");
    }else{
      if(numero > 0){
        if(numero % 2 == 0 ){
          System.out.println("El numero es positivo y par");
        }else{
          System.out.println("El numero es positivo e impar");
        }
      }else{
        if(numero % 2 == 0 ){
          System.out.println("El numero es negativo y par");
        }else{
          System.out.println("El numero es negativo e impar");
        }
      }
    }
    sc.close();
  }
  
}
