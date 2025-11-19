public class Person2 {
    String name;
    int age;
    
    public Person2 (int age, String name) {
        this.age = age;
        this.name = name;
    }
    public static void main (String[] args) {
        Person2 person2 = new Person2(30, "Alice"); 
        System.out.println(person2.toString());
        System.out.println(person2);
    }
    public String toString() {
        return "My name is " + this.name + " and my age is " + this.age;
    }
}
