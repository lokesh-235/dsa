package dsa;

class A{
	public void display() {
		System.out.println("class A");
	}
}
class B extends A{
	public void display() {
		System.out.println("class A");
	}
}

public class Main {
	public static void main(String[] args) {
		A obj = new B();
		obj.display();
	}
}
