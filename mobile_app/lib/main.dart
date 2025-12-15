import 'dart:io';
import 'package:flutter/material.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: 'Mobile Socket App',
      theme: ThemeData(
        primarySwatch: Colors.deepPurple,
      ),
      home: const SocketPage(),
    );
  }
}

class SocketPage extends StatefulWidget {
  const SocketPage({super.key});

  @override
  State<SocketPage> createState() => _SocketPageState();
}

class _SocketPageState extends State<SocketPage> {
  Socket? socket;
  String status = "Not connected";


  final String serverIp = "192.168.0.105";
  final int serverPort = 3005;

  Future<void> connectServer() async {
    setState(() {
      status = "Connecting...";
    });

    try {
      socket = await Socket.connect(
        serverIp,
        serverPort,
        timeout: const Duration(seconds: 10),
      );

      setState(() {
        status = "Connected to Desktop";
      });

      socket!.listen(
            (data) {
          final message = String.fromCharCodes(data).trim();
          setState(() {
            status = "Received from Desktop: $message";
          });
        },
        onError: (error) {
          setState(() {
            status = "Error: $error";
          });
        },
        onDone: () {
          setState(() {
            status = "Connection closed by Desktop";
          });
          socket?.destroy();
        },
      );
    } catch (e) {
      setState(() {
        status = "Connection failed: $e";
      });
      print("Socket connect error: $e");
    }
  }

  void sendData() {
    if (socket != null) {
      try {
        socket!.write("Data Send\n");
        socket!.flush();
        setState(() {
          status = "Data sent to Desktop";
        });
      } catch (e) {
        setState(() {
          status = "Failed to send data: $e";
        });
      }
    } else {
      setState(() {
        status = "Not connected. Press CONNECT first.";
      });
    }
  }

  @override
  void dispose() {
    socket?.close();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("Mobile Socket App")),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Text(
              status,
              textAlign: TextAlign.center,
              style: const TextStyle(fontSize: 16),
            ),
            const SizedBox(height: 20),
            ElevatedButton(
              onPressed: connectServer,
              child: const Text("CONNECT"),
            ),
            const SizedBox(height: 10),
            ElevatedButton(
              onPressed: sendData,
              child: const Text("SEND"),
            ),
          ],
        ),
      ),
    );
  }
}
