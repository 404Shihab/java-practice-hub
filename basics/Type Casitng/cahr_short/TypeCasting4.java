import java.lang.*;
public class TypeCasting4{
	public static void main (String[] args)
	{
		char c = 's';
		short s = 19;
		System.out.println(c);
		System.out.println(s);
		s=(short)c;
		System.out.println(c);
		System.out.println(s);
	}
}