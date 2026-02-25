public class Main {
    public static void main(String[] args) throws Exception{
        System.out.println("Hello from external terminal!");
        System.out.println("Press Enter to exit...");
        ChatServer srv = new ChatServer();
        srv.startServer();
        
    }
}
