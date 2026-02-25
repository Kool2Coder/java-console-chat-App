import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ChatClient {

    public void start() {
        System.out.println("Connecting to server...");

        try (Socket socket = new Socket("localhost", 5000);
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             OutputStreamWriter writer = new OutputStreamWriter(
                     socket.getOutputStream(), StandardCharsets.UTF_8);
             Scanner console = new Scanner(System.in)) {

            System.out.println("Connected to server.");

            // Thread to read messages from server
            Thread readThread = new Thread(() -> {
                try {
                    String msg;
                    while ((msg = reader.readLine()) != null) {
                        System.out.println("Server: " + msg);
                        if ("exit".equalsIgnoreCase(msg)) {
                            System.out.println("Server closed the chat.");
                            break;
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Read thread stopped: " + e.getMessage());
                }
            });

            readThread.start();

            // Main thread: send messages to server
            while (true) {
                String toSend = console.nextLine();
                writer.write(toSend + "\n");
                writer.flush();

                if ("exit".equalsIgnoreCase(toSend)) {
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Client stopped.");
    }
}