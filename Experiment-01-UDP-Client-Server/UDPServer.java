import java.net.*;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(9876);
        System.out.println("Server Started...");

        byte[] buffer = new byte[1024];
        DatagramPacket request = new DatagramPacket(buffer, buffer.length);
        socket.receive(request);

        String sentence = new String(request.getData(), 0, request.getLength());
        System.out.println("Received: " + sentence);

        String[] shortWords = {
            "tbh", "ig", "tbf", "atm", "irl", "lol", "asap",
            "omg", "ttyl", "idk", "nvm", "idc", "rn"
        };
        String[] fullWords = {
            "to be honest", "I guess", "to be fair", "at the moment",
            "in real life", "laughing out loud", "as soon as possible",
            "oh my God", "talk to you later", "I don't know",
            "never mind", "I don't care", "right now"
        };

        for (int i = 0; i < shortWords.length; i++) {
            sentence = sentence.replaceAll("\\b" + shortWords[i] + "\\b", fullWords[i]);
        }

        byte[] data = sentence.getBytes();
        DatagramPacket reply = new DatagramPacket(
            data, data.length, request.getAddress(), request.getPort()
        );
        socket.send(reply);
        System.out.println("Translation Sent.");
        socket.close();
    }
}
