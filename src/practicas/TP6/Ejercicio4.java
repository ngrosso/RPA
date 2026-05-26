package TP6;

import java.util.Scanner;

public class Ejercicio4 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Generando recibo...");
    System.out.print("Ingrese nombre del producto: ");
    String nombreProducto = sc.nextLine();
    System.out.print("Ingrese precio unitario: ");
    double precioUnitario = sc.nextFloat();
    System.out.print("Ingrese cantidad de productos: ");
    int cantProductos = sc.nextInt();
    System.out.println("Ingrese metodo de pago (Efectivo/Transferencia)");
    String metodoPago = sc.nextLine();
    sc.close();
    double precioTotal = precioUnitario * cantProductos;
    if(metodoPago.equals("Efectivo")){
    //TODO: Terminar
    }
    System.out.println("El precio total de " + cantProductos + " unidades de " + nombreProducto + " es: "
        + precioTotal);
  }
}
