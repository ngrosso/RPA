package TP4;

import java.util.Scanner;

/**
 *
 * @author zephi
 */
public class Ejercicio1 {
  public static void main(String[] args) {
    // Ejercicio 1
    System.out.println("Ejercicio 1:");
    Scanner sc = new Scanner(System.in);
    int tempCelsius = sc.nextInt();
    sc.close();
    double tempFahrenheit;
    tempFahrenheit = (tempCelsius * 1.8)+32;
    System.out.println("La temperatura en Celsius de "+tempCelsius+"°C convertidos a Fahrenheit es "+tempFahrenheit+"°F");
    
  }

}
