package org.example.ui;

import javax.swing.*;
import java.awt.*;
import org.example.server.SocketServer;

public class ConnectionFrame extends JFrame {

    private SocketServer server;
    private Runnable onConnected;

    public ConnectionFrame() {
        setTitle("IGNITE TECHNOLOGY - Connection Page");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        server = new SocketServer();

        JLabel header = new JLabel("IGNITE TECHNOLOGY", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(new Color(0, 102, 204));
        add(header, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setLayout(new GridLayout(2,1,10,10));

        JButton dbBtn = new JButton("CONNECT TO DATABASE");
        JButton mobileBtn = new JButton("CONNECT TO MOBILE");

        dbBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        mobileBtn.setFont(new Font("Arial", Font.PLAIN, 16));

        dbBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,"Database Connected Successfully!"));
        mobileBtn.addActionListener(e -> {
            if (onConnected != null) {
                onConnected.run();
            }
            JOptionPane.showMessageDialog(this,"Mobile Connected Successfully!");
        });

        centerPanel.add(dbBtn);
        centerPanel.add(mobileBtn);
        add(centerPanel, BorderLayout.CENTER);
    }

    public void setOnConnected(Runnable onConnected) {
        this.onConnected = onConnected;
    }

    public SocketServer getServer() {
        return server;
    }
}
