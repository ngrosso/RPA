package TP4;

import java.util.Scanner;

public class Ejercicio5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Generando recibo...");
    System.out.print("Ingrese nombre del producto: ");
    String nombreProducto = sc.nextLine();
    System.out.print("Ingrese precio unitario: ");
    double precioUnitario = sc.nextDouble();
    System.out.print("Ingrese cantidad de productos: ");
    int cantProductos = sc.nextInt();
    System.out.print("Ingrese porcentaje de IVA a aplicar: ");
    double impuesto = sc.nextDouble();
    sc.close();
    double precioTotal = precioUnitario * cantProductos;
    double precioTotalConImpuesto = precioTotal + precioTotal * (impuesto / 100);
    System.out.println("El precio total de " + cantProductos + " unidades de " + nombreProducto + " es: $"
        + precioTotalConImpuesto + " (Precio sin impuestos: $" + precioTotal + ")");
  }

}
