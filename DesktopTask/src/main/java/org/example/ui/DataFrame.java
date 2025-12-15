package org.example.ui;

import org.example.server.SocketServer;
import org.example.db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DataFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JLabel statusLabel;

    public DataFrame(SocketServer server) {
        setTitle("IGNITE TECHNOLOGY - Data Preview");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel header = new JLabel("IGNITE TECHNOLOGY", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(new Color(0, 102, 204));
        add(header, BorderLayout.NORTH);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Data / IP");
        model.addColumn("Created At");

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        statusLabel.setForeground(new Color(0, 153, 0));
        add(statusLabel, BorderLayout.SOUTH);

        loadDataFromDB();

        server.setListener(data -> SwingUtilities.invokeLater(() -> {
            statusLabel.setText("SAVED SUCCESSFULLY");
            loadDataFromDB();
        }));
    }

    private void loadDataFromDB() {
        try (Connection con = DBConnection.connect();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM messages")) {

            model.setRowCount(0);
            while (rs.next()) {
                int id = rs.getInt("id");
                String data = rs.getString("data");
                String createdAt = rs.getString("created_at");
                model.addRow(new Object[]{id, data, createdAt});
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
