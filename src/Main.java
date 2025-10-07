public class Main {
    public static void main(String[] args){
        System.out.println("=== PBO: Inheritance & Polymorphism ===");
        
        Anime genericAnime = new Anime("Unknown");
        Dog dog = new Dog("Budy");
        Cat cat = new Cat("Lion");

        //Demontrasi dasar class & method
        genericAnime.speak();
        dog.speak();
        cat.speak();


        //Pulymorphism: satu refernsi untuk berbagi objek
        Anime[] animals = {dog, cat, new Dog("Rocky"), new Cat("Millo")};

        System.out.println("\n===Demonstrasi Polumorphism ===");
        for (Anime a : animals){
            a.speak(); //method yang di panggil tergantung objek sebenarnya
        }
    }
}
