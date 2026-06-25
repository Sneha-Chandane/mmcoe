package Person;

public class Person {

    private String name;
    private int age;

    public Person() {
    	this("Anonymos", -1)
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void print() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {

        Person p1 = new Person("Polo", 21);

        p1.print();
        
        Person p2 = new Person();

        p2.print();
        
        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());

        
    }
}