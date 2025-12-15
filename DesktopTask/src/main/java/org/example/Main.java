package org.example;

import javax.swing.*;
import org.example.server.SocketServer;
import org.example.ui.ConnectionFrame;
import org.example.ui.DataFrame;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            ConnectionFrame connectFrame = new ConnectionFrame();

            connectFrame.setOnConnected(() -> {
                SocketServer server = connectFrame.getServer();
                server.start(3005); // start server

                DataFrame dataFrame = new DataFrame(server);
                dataFrame.setVisible(true);
            });

            connectFrame.setVisible(true);
        });
    }
}
