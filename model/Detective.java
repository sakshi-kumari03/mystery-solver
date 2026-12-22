package model;

public class Detective extends Person {

    private int casesSolved;

    public Detective(String name) {
        super(name);
        this.casesSolved = 0;
    }

    public Detective(String name, int casesSolved) {
        super(name);
        this.casesSolved = casesSolved;
    }

    public int getCasesSolved() {
        return casesSolved;
    }

    public void setCasesSolved(int casesSolved) {
        this.casesSolved = casesSolved;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Detective | Name: " + getName()
                + " | Cases solved: " + casesSolved);
    }
}