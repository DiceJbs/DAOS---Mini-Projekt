package Opgave_8C;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

//Daos Projekt - John, Gustav og Catrina
//Opgave 8c

public class opgave8c {
    public static void main(String[] args) {
        try {
            BufferedReader inLine = new BufferedReader(new InputStreamReader(System.in));
            System.out.print("Indtast eksamens navn: ");
            String eksamensNavn = inLine.readLine();
            System.out.print("Indtast termin: ");
            String termin = inLine.readLine();

            Connection minConnection;
            minConnection = DriverManager.getConnection(
                    "jdbc:sqlserver://localhost\\SQLExpress;databaseName=KarakterRegistreringsSystem;user=sa;password=thh84any;");

            String sql = "SELECT s.studienummer, s.navn, f.karakter FROM Forsoeg f JOIN Studerende s ON f.studienummer = s.studienummer JOIN Eksamensafvikling ea ON f.eksamensafviklingId = ea.eksamensafviklingId JOIN Eksamen e ON e.eksamensId = ea.eksamensId WHERE e.navn = ? AND ea.termin = ? ORDER BY s.navn";

            try (PreparedStatement prestmt = minConnection.prepareStatement(sql)) {
                prestmt.setString(1, eksamensNavn);
                prestmt.setString(2, termin);

            try (ResultSet rs = prestmt.executeQuery()) {
                System.out.println("Id\tNavn\t\tKarakter");

                boolean found = false;
                while (rs.next()) {
                    found = true;
                    int id = rs.getInt("studienummer");
                    String navn = rs.getString("navn");
                    String karakter = rs.getString("karakter");
                    System.out.printf("%d\t%-15s%s%n", id, navn, karakter);
                }

                if (!found) {
                    System.out.println("Ingen resultater fundet for denne eksamen og termin.");
                }
            }
        }

    } catch (Exception e) {
        System.out.println("Fejl: " + e.getMessage());
    }
    }
}
