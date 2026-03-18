package main;

public class intiger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Math
		int a = 5 , b = 6;
		int radius = 4;
		int p = 49;
		double area = Math.pow(radius, 2) * Math.PI;
		// rectangle
		int raduis = 8;
		int height = 14;
		double cylender = Math.pow(raduis, 2)* Math.PI * height ;
		double cone = (Math.pow(raduis, 2)* Math.PI * height)/3;
		//System.out.println("the maximun is: "+Math.max(a,b));
		//System.out.println("the minimun is: "+Math.min(a,b));
		//System.out.println("the radius is: "+area); 
		//System.out.println("the squaroot of "+p+" is : "+Math.sqrt(p));
		System.out.println("the volume of the culinder: "+cylender);
		System.out.println("the volume of the Cone: "+cone);
		
		
		
		
		
		

	}

}
