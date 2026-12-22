package service;

import database.DBConnection;
import model.Case;

import ui.ConsoleUI;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import model.Detective;
import model.Suspect;

public class CaseManager {

    public void viewCases() {
        String sql = "SELECT case_id, title, status FROM cases";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            printCases(rs);

        } catch (SQLException e) {
            ConsoleUI.error("Database error: " + e.getMessage());
        }
    }

    public void viewCases(String status) {
        String sql = "SELECT case_id, title, status FROM cases WHERE status = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);              // fills the first ?
            try (ResultSet rs = ps.executeQuery()) {
                printCases(rs);
            }

        } catch (SQLException e) {
            ConsoleUI.error("Database error: " + e.getMessage());
        }
    }

    public Case getCaseById(int caseId) {
        String sql = "SELECT * FROM cases WHERE case_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, caseId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Case(
                            rs.getInt("case_id"),
                            rs.getString("title"),
                            rs.getString("description"),
                            rs.getString("correct_culprit"),
                            rs.getString("status"));
                }
            }

        } catch (SQLException e) {
            ConsoleUI.error("Database error: " + e.getMessage());
        }
        return null;   
    }

        private void printCases(ResultSet rs) throws SQLException {
        ConsoleUI.heading("CASE LIST");
        System.out.printf("%-5s %-28s %s%n", "ID", "TITLE", "STATUS");
        ConsoleUI.line();

        boolean found = false;
        while (rs.next()) {
            found = true;
            String status = rs.getString("status");

            String shownStatus;
            if (status.equals(Case.SOLVED)) {
                shownStatus = ConsoleUI.color(ConsoleUI.GREEN, status);
            } else {
                shownStatus = ConsoleUI.color(ConsoleUI.RED, status);
            }

            System.out.printf("%-5d %-28s %s%n",
                    rs.getInt("case_id"),
                    rs.getString("title"),
                    shownStatus);
        }

        if (!found) {
            ConsoleUI.info("No cases found.");
        }
    }

    public ArrayList<Suspect> getSuspects(int caseId) {
        ArrayList<Suspect> list = new ArrayList<>();
        String sql = "SELECT suspect_id, name, details FROM suspects WHERE case_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, caseId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Suspect(rs.getInt("suspect_id"),
                            rs.getString("name"),
                            rs.getString("details")));
                }
            }

        } catch (SQLException e) {
            ConsoleUI.error("Database error: " + e.getMessage());
        }
        return list;
    }

    public void viewSuspects(int caseId) {
        ArrayList<Suspect> suspects = getSuspects(caseId);
        ConsoleUI.heading("SUSPECTS");

        if (suspects.isEmpty()) {
            ConsoleUI.info("No suspects found for this case.");
        }
        for (Suspect s : suspects) {
            System.out.print("[" + s.getSuspectId() + "] ");
            s.displayRole();         
        }
    }

    public void viewClues(int caseId) {
        String sql = "SELECT clue_description FROM clues WHERE case_id = ?";
        ConsoleUI.heading("CLUES");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, caseId);
            try (ResultSet rs = ps.executeQuery()) {
                int number = 1;
                while (rs.next()) {
                    System.out.println(number + ". " + rs.getString("clue_description"));
                    number++;
                }
                if (number == 1) {
                    ConsoleUI.info("No clues found for this case.");
                }
            }

        } catch (SQLException e) {
            ConsoleUI.error("Database error: " + e.getMessage());
        }
    }

    private String findSuspectName(int caseId, String input) {
        for (Suspect s : getSuspects(caseId)) {
            if (s.getName().equalsIgnoreCase(input)) {
                return s.getName();
            }
            if (String.valueOf(s.getSuspectId()).equals(input)) {
                return s.getName();
            }
        }
        return null;
    }

    public boolean submitAccusation(Detective detective, Case c, String input) {
        String accused = findSuspectName(c.getCaseId(), input);

        if (accused == null) {
            ConsoleUI.error("That is not a suspect in this case.");
            return false;
        }

        boolean correct = accused.equalsIgnoreCase(c.getCorrectCulprit());

        String result;
        if (correct) {
            result = "Correct";
        } else {
            result = "Wrong";
        }
        saveResult(c.getCaseId(), detective.getName(), accused, result);

        if (correct) {
            updateStatus(c.getCaseId(), Case.SOLVED);
            c.setStatus(Case.SOLVED);
            ConsoleUI.success("Correct! " + accused + " is the culprit. Case solved!");
        } else {
            ConsoleUI.error("Wrong accusation. " + accused
                    + " is not the culprit. Review the clues and try again.");
        }
        return correct;
    }

    private void saveResult(int caseId, String detectiveName, String accused, String result) {
        String sql = "INSERT INTO investigation_results "
                + "(case_id, detective_name, accused_suspect, result) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, caseId);
            ps.setString(2, detectiveName);
            ps.setString(3, accused);
            ps.setString(4, result);
            ps.executeUpdate();

        } catch (SQLException e) {
            ConsoleUI.error("Database error: " + e.getMessage());
        }
    }

    private void updateStatus(int caseId, String status) {
        String sql = "UPDATE cases SET status = ? WHERE case_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, caseId);
            ps.executeUpdate();

        } catch (SQLException e) {
            ConsoleUI.error("Database error: " + e.getMessage());
        }
    }


    public boolean addCase(Case c, ArrayList<Suspect> suspects, ArrayList<String> clues) {
        String caseSql = "INSERT INTO cases (title, description, correct_culprit) VALUES (?, ?, ?)";
        String suspectSql = "INSERT INTO suspects (case_id, name, details) VALUES (?, ?, ?)";
        String clueSql = "INSERT INTO clues (case_id, clue_description) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            int newId = 0;
            try (PreparedStatement ps = con.prepareStatement(caseSql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, c.getTitle());
                ps.setString(2, c.getDescription());
                ps.setString(3, c.getCorrectCulprit());
                ps.executeUpdate();

                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        newId = keys.getInt(1);
                    }
                }
            }

            try (PreparedStatement ps = con.prepareStatement(suspectSql)) {
                for (Suspect s : suspects) {
                    ps.setInt(1, newId);
                    ps.setString(2, s.getName());
                    ps.setString(3, s.getDetails());
                    ps.executeUpdate();
                }
            }

            try (PreparedStatement ps = con.prepareStatement(clueSql)) {
                for (String clue : clues) {
                    ps.setInt(1, newId);
                    ps.setString(2, clue);
                    ps.executeUpdate();
                }
            }

            return true;

        } catch (SQLException e) {
            ConsoleUI.error("Database error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteCase(int caseId) {
        String sql = "DELETE FROM cases WHERE case_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, caseId);
            return ps.executeUpdate() > 0;   // number of rows deleted

        } catch (SQLException e) {
            ConsoleUI.error("Database error: " + e.getMessage());
            return false;
        }
    }
    public ArrayList<Case> getCases() {
        return fetchCases("SELECT * FROM cases ORDER BY case_id", null);
    }

    public ArrayList<Case> getCases(String status) {
        return fetchCases("SELECT * FROM cases WHERE status = ? ORDER BY case_id", status);
    }

    private ArrayList<Case> fetchCases(String sql, String status) {
        ArrayList<Case> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (status != null) {
                ps.setString(1, status);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Case(
                            rs.getInt("case_id"),
                            rs.getString("title"),
                            rs.getString("description"),
                            rs.getString("correct_culprit"),
                            rs.getString("status")));
                }
            }

        } catch (SQLException e) {
            ConsoleUI.error("Database error: " + e.getMessage());
        }
        return list;
    }
}