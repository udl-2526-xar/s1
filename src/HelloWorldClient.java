import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

public class HelloWorldClient {
    public static void main(String[] args) {
//        System.out.println("Hello World!");

        Socket socket;
        try {
            socket = new Socket("127.0.0.1", 12345);
            OutputStream os = socket.getOutputStream();
            DataOutputStream dos = new DataOutputStream(os);
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            String inicial = "Hello World!";
            dos.writeUTF(inicial);
            dos.flush();
            socket.close();
        } catch (IOException e) {
            System.out.println("Tenim algun problema");
            throw new RuntimeException(e);
        }

    }
}
