
package onlinejavaclass.test;
class Animal{
	void eat() {
		System.out.println("Eating....");
	}
}
class Mammal extends Animal{
	void walk() {
		System.out.println("walking....");
	}
	}
class Dog extends Mammal{
	
	void bark() {
		System.out.println("Barking....");
	}
public class Hierarchy {
	public static void main(String[] args) {
		Dog dog=new Dog() ;
		dog.eat();
		dog.bark();
		dog.walk();
		
	}
	
	}}