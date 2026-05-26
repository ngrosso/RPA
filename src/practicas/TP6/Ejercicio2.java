package TP6;

import java.util.Scanner;

public class Ejercicio2 {
  public static void main(String[] args) {
    double precioAlmuerzo = 9000;
    Scanner sc = new Scanner(System.in);
    System.out.println("Tiene carnet? (S/N)");
    //String tieneCarnet = sc.nextLine();
    char tieneCarnet = sc.nextLine().charAt(0);
    sc.close();
    if(tieneCarnet == 'S'){
    //if(tieneCarnet.equals("S")){
      double precioFinal = precioAlmuerzo - (precioAlmuerzo * 0.25);
      System.out.println("Tiene Carnet, el precio final es "+precioFinal);
    }else{
      System.out.println("No tiene Carnet, el precio final es "+precioAlmuerzo);
    }
  }
  
}
