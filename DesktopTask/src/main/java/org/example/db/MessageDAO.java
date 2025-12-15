package org.example.db;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MessageDAO {

    public static void save(String data) {
        try (Connection con = DBConnection.connect()) {
            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO messages (data) VALUES (?)"
            );
            ps.setString(1, data);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("INSERT FAILED");
            e.printStackTrace();
        }
    }
}
