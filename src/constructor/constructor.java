package constructor;

public class constructor {
	    String name;
	    int age;
	    String email;

	    
	    public constructor () {
	        name = "Unknown";
	        age = 0;
	        email = "Not provided";
	    }

	    
	    public constructor(String name, int age) {
	        this.name = name;
	        this.age = age;
	        this.email = "Not provided";
	    }

	    
	    public constructor(String name, int age, String email) {
	        this.name = name;
	        this.age = age;
	        this.email = email;
	    }

	    public void display() {
	        System.out.println("Name: " + name + ", Age: " + age + ", Email: " + email);
	    }

	    public static void main(String[] args) {
	    	constructor u1 = new constructor();
	    	constructor u2 = new constructor("shruthi", 22, "shruthi@26gmail.com");
	    	constructor u3 = new constructor("Bob", 25, "bob@example.com");

	        u1.display();
	        u2.display();
	        u3.display();
	    }
	}


