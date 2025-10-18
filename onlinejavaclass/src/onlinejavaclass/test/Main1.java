package onlinejavaclass.test;
class Shape{
	String property_color(String color) {
		return color;
	}
}
class Rectangle extends Shape{
//	double length;
//	double breadth;
	double area(double length,double breadth) {
		return length*breadth;
	}
}
class Box extends Rectangle{
	double volume(double length,double breath,double height) {
		return length*breath*height;
	}
}

public class Main1 {
	public static void main(String[] args) {
		Box box= new Box();
		System.out.println("Area of Rectangle= " + box.area(50.0,7.8));
		System.out.println("Volume of Rectangle= " +  box.volume(9.8,7.8,8.8));
		System.out.println("Color of Rectangle= " +  box.property_color("Blue"));

		
	}

}



























