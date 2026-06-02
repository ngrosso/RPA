package TP7;

import java.util.Scanner;

public class Ejercicio3 {

  public static void main(String[] args) {
    
    boolean tieneEntrada,esVip,traeAcompañante;
    Scanner sc = new Scanner(System.in);
    System.out.print("Tiene entrada? (true/false): ");
    tieneEntrada = sc.nextBoolean();
    if(tieneEntrada){
      System.out.print("Es VIP? (true/false): ");
      esVip = sc.nextBoolean();
      if(esVip){
        System.out.print("Trae acompañante? (true/false): ");
        traeAcompañante = sc.nextBoolean();
        if(traeAcompañante){
          System.out.println("Acceso VIP Doble");
        }else{
          System.out.println("Acceso VIP Simple");
        }
      }else{
        System.out.println("Acceso estandar");
      }
    }else{
      System.out.println("Acceso Denegado");
    }
    sc.close();
  }
}
