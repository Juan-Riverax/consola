import java.util.Scanner;

public class validar{
	
	public static void main(String [] arg){
	
		Scanner leer = new Scanner(System.in);
		System.out.println("Ingrese su nombre:");
		String name = leer.nextLine();
		System.out.println(name+", ingrese su año de nacimiento.");
		short actual = 2026;
		short usuario = leer.nextShort();
		byte edad = (byte)(actual-usuario);
		if(edad<18)
		{
			System.out.println("YOU SHALL NOT PASS!!!!!");
		}
		else
		{
			System.out.println("Bienvenide");
		}
	}
}