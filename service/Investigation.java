package service;

import model.Case;
import model.Detective;

import ui.ConsoleUI;

public abstract class Investigation {

    protected Detective detective;
    protected Case mysteryCase;

    public Investigation(Detective detective, Case mysteryCase) {
        this.detective = detective;
        this.mysteryCase = mysteryCase;
    }

    public abstract void investigate();

       public void showHeader() {
        ConsoleUI.heading("INVESTIGATION STARTED");
        System.out.println("Detective: " + detective.getName());
        System.out.println("Case     : " + mysteryCase.getTitle());
        ConsoleUI.line();
    }
}