
import java.io.DataInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servers {
    public static void main(String args[]) throws Exception {
        ServerSocket serversocket = new ServerSocket(7777);
        System.out.println("Server started. Waiting for client...");

        Socket socket = serversocket.accept();
        System.out.println("Client connected!");

        DataInputStream dis = new DataInputStream(socket.getInputStream());

        while (true) {
            try {
                String message = dis.readUTF();
                System.out.println("Message: " + message);
            } catch (Exception e) {
                System.out.println("Client disconnected.");
                break;
            }
        }

        dis.close();
        socket.close();
        serversocket.close();
    }
}