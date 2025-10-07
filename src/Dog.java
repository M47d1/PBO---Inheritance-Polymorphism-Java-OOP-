public class Dog extends Anime {
    public Dog(String name){
        super(name);
    }

    //overriding method dari superclass (Polymorphism)
    @Override
    public void speak(){
        System.out.println(name + "says: Woof Woof...");
    }
}
