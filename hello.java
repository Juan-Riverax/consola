import java.util.Scanner;

public class hello
{
	public static void main (String [] args)
	{
		Scanner leer = new Scanner(System.in);
		System.out.println("Ingresa tu nombre");
		String name = leer.nextLine();
		System.out.println(name+", hola desde java");
		System.out.println("La tabla del 6 es:");
		System.out.println("6 X 1 = 6");
	}
}