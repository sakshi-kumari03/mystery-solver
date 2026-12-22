package service;

import model.Case;
import model.Detective;
import ui.ConsoleUI;

public class CaseInvestigation extends Investigation {

    private CaseManager manager = new CaseManager();

    public CaseInvestigation(Detective detective, Case mysteryCase) {
        super(detective, mysteryCase);
    }

    @Override
    public void investigate() {
        showHeader();

        if (mysteryCase.getStatus().equals(Case.SOLVED)) {
            mysteryCase.displayDetails(true);    
        } else {
            mysteryCase.displayDetails();        
        }
        ConsoleUI.line();

        manager.viewSuspects(mysteryCase.getCaseId());
        manager.viewClues(mysteryCase.getCaseId());

        System.out.println();
        if (mysteryCase.getStatus().equals(Case.SOLVED)) {
            ConsoleUI.success("This case is already solved.");
        } else {
            ConsoleUI.info("This case is still open. Use option 5 to make your accusation.");
        }
    }
}