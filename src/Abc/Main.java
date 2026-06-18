package Abc;

class A{
	
	public static void k() {
		System.out.println("Im in parent class");
	}
	
	
}

class B extends A{
	
	public static void k() {
		System.out.println("Im in child class");
	}
	
}

public class Main {
	
	public static void main(String [] args) {
		
		A b = new B();
		b.k();
		
//		String  a = "Anup";
//		String b = "Anup";
//		
//		System.out.println(a==b);
//		
//		a = "Hanabar";
//		System.out.println(a==b);
//		
//		String name1 = new String("Anup");
//		String name2 = new String("Anup");
//		
//		System.out.println(name1.equals(name2));
//		System.out.println(name1 == name2);
//		
//		
//		
//		String series ="";
//		
//		for(int i=0;i<25;i++) {
//			char ch = (char)( 'a' + i);
//			series += ch; //--> Waste of Memo(Bcz Create new Object for every iteration)
//		}
//		System.out.println(series);
//		
//		//Solution Use String Builder
//		
//		StringBuilder builder = new StringBuilder();
//		
//		for(int i=0;i<25;i++) {
//			char ch = (char)('a' + i);
//			builder.append(ch); //--> Only Append to the Original One
//		}
//		
//		System.out.println(builder);
//		
//		
//		//Pretty Printing
//		
//		float f = 14.1456f;
//		
//		System.out.printf("Formatted number is %.2f", f);
//		
//		
//		//Oprator "+"
//		
//		System.out.print("\n" + ('a' + 'b'));//-->Covert into Ascii value;
	}

}
