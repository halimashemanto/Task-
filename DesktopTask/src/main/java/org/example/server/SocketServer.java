package org.example.server;

import java.io.*;
import java.net.*;
import org.example.db.MessageDAO;

public class SocketServer {

    public interface DataListener {
        void onDataReceived(String ipAddress);
    }

    private DataListener listener;

    public void setListener(DataListener listener) {
        this.listener = listener;
    }

    public void start(int port) {
        new Thread(() -> {
            try {
                ServerSocket serverSocket = new ServerSocket(port, 50, InetAddress.getByName("0.0.0.0"));
                System.out.println("Server started on port " + port);

                while (true) {
                    Socket socket = serverSocket.accept();
                    String mobileIP = socket.getInetAddress().getHostAddress();
                    System.out.println("Mobile connected: " + mobileIP);

                    BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                    String data;
                    while ((data = reader.readLine()) != null) {
                        System.out.println("Received: " + data + " | From IP: " + mobileIP);
                        MessageDAO.save(mobileIP + " : " + data); // save IP + data
                        if (listener != null) listener.onDataReceived(mobileIP + " : " + data);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}
