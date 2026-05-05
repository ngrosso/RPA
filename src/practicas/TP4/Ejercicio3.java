package TP4;

import java.util.Scanner;

public class Ejercicio3 {
  public static void main(String[] args) {

    // Ejercicio a)
    Scanner sc = new Scanner(System.in);
    System.out.print("Ingrese un numero: ");
    int num1 = sc.nextInt();
    System.out.print("Ingrese otro numero: ");
    int num2 = sc.nextInt();

    if( num1 < num2) System.out.println(num1+" < "+num2);
    if( num1 > num2) System.out.println(num1+" > "+num2);
    if( num1 == num2) System.out.println(num1+" == "+num2);
    if( num1 > num2 || num1 == num2) System.out.println(num1+" >= "+num2);
    if( num1 < num2 || num1 == num2) System.out.println(num1+" <= "+num2);
    if( num1 != num2) System.out.println(num1+" != "+num2);

    // Ejercicio b)
    System.out.print("Ingrese un caracter: ");
    char char1 = sc.next().charAt(0);
    System.out.print("Ingrese otro caracter: ");
    char char2 = sc.next().charAt(0);
    sc.close();


    if( char1 < char2) System.out.println(char1+" < "+char2);
    if( char1 > char2) System.out.println(char1+" > "+char2);
    if( char1 == char2) System.out.println(char1+" == "+char2);
    if( char1 > char2 || char1 == char2) System.out.println(char1+" >= "+char2);
    if( char1 < char2 || char1 == char2) System.out.println(char1+" <= "+char2);
    if( char1 != char2) System.out.println(char1+" != "+char2);
  }
}
