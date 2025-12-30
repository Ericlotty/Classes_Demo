package Classes_Demo;

public class Dog {
  String breed;
  boolean hasOwner;
  int age;
  boolean neutered;
  // Constructor
  public Dog(String dogBreed, boolean dogOwned, int dogYears, boolean isNeutered) {
    System.out.println("Constructor invoked!");
    breed = dogBreed;
    hasOwner = dogOwned;
    age = dogYears;
    neutered = isNeutered;
  }
  // Method to check if the dog is neutered
  public boolean isNeutered() {
    return neutered;
  }
}