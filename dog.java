public class dog extends animal{
    String breed;
    int age;

public dog(String breed, int age, Boolean alive){
    super(alive);
    this.breed = breed;
    this.age = age;
}
public void bark() {
    System.out.print("bark ");
}
}