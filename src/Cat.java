public class Cat extends Anime{
    public Cat(String name){
        super(name);
    }

    @Override
    public void speak(){
        System.out.println(name + "says: meoww..");
    }
}
