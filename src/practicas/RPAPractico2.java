/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.Scanner;

public class RPAPractico2
{
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Generando recibo...");
        System.out.print("Ingrese nombre del producto: ");
        String nombreProducto = sc.nextLine();
        System.out.print("Ingrese precio unitario: ");
        float precioUnitario = sc.nextFloat();
        System.out.print("Ingrese cantidad de productos: ");
        int cantProductos = sc.nextInt();
        float precioTotal = precioUnitario * cantProductos;
        System.out.println("El precio total de "+ cantProductos+" unidades de "+nombreProducto+" es: "+precioTotal);
    
	}
}