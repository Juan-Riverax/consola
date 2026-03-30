import java.util.Scanner;

public class tablaMulti
{
	public static void main (String [] args)
	{
		Scanner leer = new Scanner(System.in);
		System.out.println("Ingrese un numero:");
		int numero = leer.nextInt();
		System.out.println("La tabla de multiplicar del "+numero+" es:");
		System.out.println(numero+" X 1 = "+(numero*1));
		System.out.println(numero+" X 1 = "+(numero*2));
		System.out.println(numero+" X 1 = "+(numero*3));
		System.out.println(numero+" X 1 = "+(numero*4));
		System.out.println(numero+" X 1 = "+(numero*5));
		System.out.println(numero+" X 1 = "+(numero*6));
		System.out.println(numero+" X 1 = "+(numero*7));
		System.out.println(numero+" X 1 = "+(numero*8));
		System.out.println(numero+" X 1 = "+(numero*9));
		System.out.println(numero+" X 1 = "+(numero*10));
	}
}