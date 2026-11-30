import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 5000);
        Scanner sc = new Scanner(System.in);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        System.out.print("Enter your name: ");
        out.println(sc.nextLine());

        Thread receiver = new Thread(() -> {
            try {
                String message;
                while ((message = in.readLine()) != null) {
                    System.out.println(message);
                }
            } catch (IOException e) {
                if (!socket.isClosed()) System.out.println(e);
            }
        });
        receiver.start();

        while (sc.hasNextLine()) {
            String message = sc.nextLine();
            if (message.equals("exit")) break;
            out.println(message);
        }

        socket.close();
        sc.close();
    }
}
