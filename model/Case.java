package model;

public class Case {

    public static final String SOLVED = "Solved";
    public static final String UNSOLVED = "Unsolved";

    private int caseId;
    private String title;
    private String description;
    private String correctCulprit;
    private String status;

    public Case(int caseId, String title, String description,
                String correctCulprit, String status) {
        this.caseId = caseId;
        this.title = title;
        this.description = description;
        this.correctCulprit = correctCulprit;
        this.status = status;
    }

    public Case(String title, String description, String correctCulprit) {
        this.title = title;
        this.description = description;
        this.correctCulprit = correctCulprit;
        this.status = UNSOLVED;
    }

    public int getCaseId() { return caseId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCorrectCulprit() { return correctCulprit; }
    public String getStatus() { return status; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setStatus(String status) { this.status = status; }

    public void displayDetails() {
        displayDetails(false);
    }

    // Method 2 (overloaded): can also show the culprit
    public void displayDetails(boolean showCulprit) {
        System.out.println("Case ID    : " + caseId);
        System.out.println("Title      : " + title);
        System.out.println("Description: " + description);
        System.out.println("Status     : " + status);
        if (showCulprit) {
            System.out.println("Culprit    : " + correctCulprit);
        }
    }
}