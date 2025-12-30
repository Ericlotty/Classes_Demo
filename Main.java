package Classes_Demo;

public class Main {
    public static void main(String[] args) {
    System.out.println("Main method started");
    // Create three Dog objects
    Dog fido = new Dog("poodle", false, 4, true);
    Dog nunzio = new Dog("shiba inu", true, 12, false);
    Dog steve = new Dog("corgi", true, 7, false);
    
    boolean isFidoOlder = fido.age > nunzio.age;
    int totalDogYears = nunzio.age + fido.age + steve.age;
    // Array of dogs to count neutered ones
    Dog[] dogs = {fido, nunzio, steve };
    int totalNeutered = 0;
    for (int i = 0; i < dogs.length; i++) {
      if (dogs[i].isNeutered()) {
        totalNeutered++;
      }
    }

    System.out.println("Three dogs created: a " + fido.breed + ", a " + nunzio.breed + ", and a " + steve.breed);
    System.out.println("The statement that fido is an older dog is: " + isFidoOlder);
    System.out.println("The total age of the dogs is: " + totalDogYears);
    System.out.println("How many dogs have been neutered: " + totalNeutered);
    System.out.println("Main method finished");
    }
}
