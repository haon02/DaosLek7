package opgave03;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class opgave3 {
    public static void main(String[] args) {

        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Find telefonnummer på medarbejder ");
            System.out.println("Indtast navn: ");
            String navn = scanner.nextLine();


            Connection minConnection;
            minConnection = DriverManager.getConnection(
                    "jdbc:sqlserver://localhost\\SQLExpress;databaseName=DaosLek3;user=sa;password=120702;");

            String sql = "select mobil from Medarbejder where navn = ? ";// preparedStatement
            PreparedStatement prestmt = minConnection.prepareStatement(sql);
            prestmt.clearParameters();
            prestmt.setString(1, navn);

            ResultSet rs = prestmt.executeQuery();
            if (rs.next()) {
                String mobil = rs.getString("mobil");
                System.out.println("Telefonnummeret er: " + mobil);
            } else {
                System.out.println("Medarbejderen blev ikke fundet.");
            }

            if (prestmt != null)
                prestmt.close();
            if (minConnection != null)
                minConnection.close();
        } catch (Exception e) {
            System.out.println("fejl:  " + e.getMessage());
        }
    }

}


