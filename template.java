
public class template{
    public static void  main(String[] args) {
        dog newDog = new dog("golden retriever", 3, true);
        System.out.println(newDog.age);
        System.out.println(newDog.breed);
        System.out.println(newDog.alive);
        for(int i = 0; i < 5; i++){
            newDog.bark();
        }
    }
}