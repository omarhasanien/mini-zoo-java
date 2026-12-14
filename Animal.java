package edu.zuj.oop.week10.lecture;

public class Animal {
  private String name;

    public Animal() {
    }

    public Animal(String name) {
        this.name = name;
    }
  
  public void Eat(){
      System.out.println(name + " is Eating ");}
  
  public void Walk(){
      System.out.println(name + " is Walking ");}
  
  public void Jump(){
      System.out.println(name + " is Jumping ");}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Animal{" + "name=" + name + '}';
    }
  
   
}
