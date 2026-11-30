import java.net.*;
import java.util.Scanner;

public class TimeClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        DatagramSocket socket = new DatagramSocket();

        System.out.print("Enter server IP address: ");
        InetAddress ip = InetAddress.getByName(sc.nextLine());
        System.out.print("Enter server port number: ");
        int port = sc.nextInt();

        byte[] data = "TIME_REQUEST".getBytes();
        DatagramPacket request = new DatagramPacket(data, data.length, ip, port);
        socket.send(request);

        byte[] buffer = new byte[1024];
        DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
        socket.receive(reply);

        String time = new String(reply.getData(), 0, reply.getLength());
        System.out.println("Time received from server: " + time);
        socket.close();
        sc.close();
    }
}
