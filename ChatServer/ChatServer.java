import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ChatServer {

    private boolean isRunning = true;

    public void startServer() {
                try (ServerSocket srvSoc = new ServerSocket(5000);
                     Socket soc = srvSoc.accept();
                     BufferedReader reader = new BufferedReader(
                             new InputStreamReader(soc.getInputStream(), StandardCharsets.UTF_8));
                     OutputStreamWriter writer = new OutputStreamWriter(
                             soc.getOutputStream(), StandardCharsets.UTF_8);
                            Scanner console = new Scanner(System.in);) {
                                 System.out.println("Server is running on port 5000");
                                 System.out.println("Waiting for client to connect...");
                                 //Thread to read message from client
                      Thread ReaderThread = new Thread(()->{
                        try {
                            String clientMessage ;
                            while((clientMessage = reader.readLine()) != null){
                                System.out.println("Client: "+clientMessage);
                            }
                        } catch (Exception e) {
                            System.out.println("Read Thread Has Stopped: "+e);
                        }
                        });
                        ReaderThread.start();

                    // simple reply
                    while(isRunning){
                        String toSend = console.nextLine();
                        writer.write(toSend + "\n");
                        writer.flush();
                        if ("exit".equalsIgnoreCase(toSend)) {
                            break;
                        }
                    }
                }
            

        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Server stopped.");
    }
}