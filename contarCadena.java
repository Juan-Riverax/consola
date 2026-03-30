public class contarCadena
{
	public static int contar(String palabra)
	{
		int letras = palabra.length();	
		return letras;
	}
	
	public static void main (String [] arg)
	{
	String palabra = "Hola Mundo";
	contar(palabra);
	}
}