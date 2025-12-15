package org.example.service;

import org.example.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DataService {


        public static void save(String data) {
            String sql = "INSERT INTO messages(data) VALUES(?)";

            try (Connection con = DBConnection.connect();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, data);
                ps.executeUpdate();

                System.out.println("✅ Data saved: " + data);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }


}
