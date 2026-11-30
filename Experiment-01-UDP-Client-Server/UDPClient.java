import java.net.*;
import java.util.Scanner;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        DatagramSocket socket = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("localhost");

        System.out.print("Enter a sentence: ");
        byte[] data = sc.nextLine().getBytes();
        DatagramPacket request = new DatagramPacket(data, data.length, ip, 9876);
        socket.send(request);

        byte[] buffer = new byte[4096];
        DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
        socket.receive(reply);

        String sentence = new String(reply.getData(), 0, reply.getLength());
        System.out.println("Translated Sentence: " + sentence);
        socket.close();
        sc.close();
    }
}
