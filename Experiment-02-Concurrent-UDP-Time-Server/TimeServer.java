import java.net.*;
import java.util.Date;

public class TimeServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(9876);
        System.out.println("Concurrent UDP Time Server Started...");

        while (true) {
            byte[] buffer = new byte[1024];
            DatagramPacket request = new DatagramPacket(buffer, buffer.length);
            socket.receive(request);

            new RequestHandler(socket, request).start();
        }
    }
}

class RequestHandler extends Thread {
    DatagramSocket socket;
    DatagramPacket request;

    RequestHandler(DatagramSocket socket, DatagramPacket request) {
        this.socket = socket;
        this.request = request;
    }

    public void run() {
        try {
            String time = new Date().toString();
            byte[] data = time.getBytes();

            DatagramPacket reply = new DatagramPacket(
                data, data.length, request.getAddress(), request.getPort()
            );
            socket.send(reply);
            System.out.println("Time sent to " + request.getAddress()
                + ":" + request.getPort() + " -> " + time);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
