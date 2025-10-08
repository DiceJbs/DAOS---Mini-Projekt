package Opgave_8A;

import java.sql.*;
import java.util.Scanner;

public class Opgave8A {
    public static void main(String[] args) {

        try {
            Scanner scanner = new Scanner(System.in);
            Connection minConnection;
            minConnection = DriverManager.getConnection(
                    "jdbc:sqlserver://JOHN_LYSPRO\\SQLEXPRESS;databaseName=DAOS_Projekt;user=sa;password=Frodo3125;"
            );
            System.out.println("Indsæt data: ");

            System.out.println("Indsæt eksamensafviklingId: ");
            int eksamensafviklingId = Integer.parseInt(scanner.nextLine());


            System.out.println("Indsæt studienummer: ");
            int studienummer = Integer.parseInt(scanner.nextLine());

            System.out.println("Indsæt karakter (-03, 00, 2, 4, 7, 10, 12): ");
            String karakter = scanner.nextLine();

            int karakterinput = 0;

            try {
                karakterinput = parseKarakter(karakter);
            } catch (NumberFormatException e) {
                System.out.println("Invalid karakter input");
                return;
            }

            String statusPaaStuderende = null;

            int erAktiv = 0;

            int forsoegsId = getNextForsoegId(minConnection);

            String sql = "Insert into Forsoeg (forsoegId, eksamensafviklingId, statusPaaStuderende, karakter, erAktiv, studienummer) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            try {
                PreparedStatement pstmt = minConnection.prepareStatement(sql);
                pstmt.setInt(1, forsoegsId);
                pstmt.setInt(2, eksamensafviklingId);
                pstmt.setString(3, statusPaaStuderende);
                pstmt.setInt(4, karakterinput);
                pstmt.setInt(5, erAktiv);
                pstmt.setInt(6, studienummer);

                int rows = pstmt.executeUpdate();
                if (rows > 0) {
                    System.out.println("Inserted succesfully");
                } else {
                    System.out.println("Insert failed");
                }
            } catch (SQLException e) {
                System.out.println("FejlKode: " + e.getErrorCode());
                System.out.println("Fejl: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("FejlKode: " + e.getErrorCode());
        } catch (Exception e) {
            System.out.println("Fejl: " + e.getMessage());
        }
    }

    private static int parseKarakter(String k) {
        if (k.equals("-03")) {
            return -3;
        } else if (k.equals("00")) {
            return 0;
        } else {
            return Integer.parseInt(k);
        }
    }

    private static int getNextForsoegId(Connection conn ) throws SQLException {
        String sql = "SELECT MAX(forsoegID) FROM Forsoeg";
        try (Statement stmt = conn.createStatement();
        ResultSet res = stmt.executeQuery(sql)){
            if (res.next()) {
                return res.getInt(1) + 1;
            } else {
                return 1;
            }
        }
    }
}
