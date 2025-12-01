import java.lang.*;
public class TypeCasting5{
	public static void main (String[] args)
	{
		float f = 19.30f;
        char c='P';
        System.out.println(f);
		System.out.println(c);
        c = (char) f;
        System.out.println(f);
        System.out.println(c);
	}
}