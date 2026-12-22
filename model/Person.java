package model;

public class Person {

    private String name;                    
    private static int personCount = 0;     

    public Person(String name) {
        this.name = name;
        personCount++;                      
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static int getPersonCount() {
        return personCount;
    }

    public void displayRole() {
        System.out.println("Role: Person | Name: " + name);
    }
}