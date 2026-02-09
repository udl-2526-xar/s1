import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

//Ampliacions - HomeWork
//Fes que el client pugui rebre l’adreça ip on es connecta via el primer paràmetre de la crida
//Envia un double després de l’string (i llegeix-lo i printa’l des del server)
//Prova d’enviar / rebre l’enter amb el mètode readInt o llegint 4 bytes amb el mètode readByte
//Envia un booleà després (i llegeix-lo i printa’l des del server)
//Prova de llegir l’string amb els mètodes readShort() per saber-ne la longitud en bytes
//  i un bucle de readByte() per llegir els caràcters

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
