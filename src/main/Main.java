package main;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "Abdelsalam";
		int age = 23;
		int a= 2, b = 3 ;
		int c= a + b;
		
		int product = a * b;
		int modulus = a % b;
		float division = a / b;
		int different = a - b;
		
		String text1 = "we are class A student in conputer science";
		String text2 = "im a web developer";
		String text3 = "             Hello           ";
		String text4 = text1.concat(text3);
		String text5 = "i\'m in class A";
		System.out.println("Hello,"+ name+ " you are " +age+ " years old.");
		System.out.println( "your lenght: " +name.length());
		System.out.println("result: "+a+" + " +b+" = "+c);
		System.out.println("Capital Name: "+name.toUpperCase());
		System.out.println("LOWER Name: "+name.toLowerCase());
		System .out .println("the product of " +a+ " and " +b+" is " +product);
		System .out .println("the modulus of " +a+ " and " +b+" is " +modulus);
		System .out .println("the division of " +a+ " and " +b+" is " +division);
		System .out .println("the substranction of " +a+ " and " +b+" is " +different);
		System.out.println("location: the located at "+text1.indexOf("student"));
		System.out.println("the character on seventh position is: "+text1.charAt(7));
		System.out.println("verification: "+text1.equals(text2));
		System.out.println("the text before is: "+text3+ "and the text now is: "+text3.trim());
		System.out.println("concatinated text: "+text4);
		System.out.println(text5);
		
		
		
	}

}
