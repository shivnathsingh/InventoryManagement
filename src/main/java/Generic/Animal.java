package Generic;

/*
This class to show use case of Extend and Super in Generic
extends: using this we can call use for all the children type
super: using this we can use for all the parent type
 */

public class Animal {

    String name;
    public Animal(String name)
    {
        this.name=name;
    }
    public void printAnimalName()
    {
        System.out.println(" Animal name "+this.name);
    }
}

class Dog extends Animal
{
    int legs;
    Dog(String name, int legs)
    {
        super(name);
        this.legs=legs;
    }

    public void getAnimallegs()
    {
        System.out.println(" legs "+this.legs);
    }

}

class A <T extends Dog>
{
    T colour;
    A(String name,int legs,T colour)
    {
        super();
        this.colour=colour;
    }

    public void typeOfDog()
    {
        System.out.println("Type of Dog is A");
    }

    public T getColour()
    {
        return this.colour;
    }

}


