package opgave05;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.*;
import java.util.Scanner;

public class opgave5 {
        public static void main(String[] args) {
            try {
                System.out.println("Opret Tidsregistrering ");
                BufferedReader inLine = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Indtast tidsId: ");
                String tidsId = inLine.readLine();
                System.out.println("Indtast startTid: ");
                String startTid = inLine.readLine();
                System.out.println("Indtast slutTid: ");
                String slutTid = inLine.readLine();
                System.out.println("Indtast arbejdsbeskrivelse: ");
                String beskrivelseAfArbejde = inLine.readLine();
                System.out.println("Indtast dato for registrering: ");
                String datoForRegistrering = inLine.readLine();

                Connection minConnection;
                minConnection = DriverManager.getConnection(
                        "jdbc:sqlserver://localhost\\SQLExpress;databaseName=DaosLek3;user=sa;password=120702;");

                String sql = "insert into Tidsregistrering values(?,?,?,?,?,?,?) ";// preparedStatement
                PreparedStatement prestmt = minConnection.prepareStatement(sql);
                prestmt.clearParameters();

                prestmt.setInt(1, Integer.parseInt(tidsId.trim()));
                prestmt.setString(2, Time.parse(startTid.trim()));
                prestmt.setInt(3, Integer.parseInt(alder.trim()));

                prestmt.executeUpdate();
                System.out.println("Medlem indsat");

                if (prestmt != null)
                    prestmt.close();
                if (minConnection != null)
                    minConnection.close();
            } catch (Exception e) {
                System.out.println("fejl:  " + e.getMessage());
            }
        }

}
