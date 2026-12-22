package model;

public class Suspect extends Person {

    private int suspectId;
    private String details;

    public Suspect(int suspectId, String name, String details) {
        super(name);
        this.suspectId = suspectId;
        this.details = details;
    }

    public Suspect(String name, String details) {
        super(name);
        this.details = details;
    }

    public int getSuspectId() {
        return suspectId;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Suspect | Name: " + getName()
                + " | Details: " + details);
    }
}