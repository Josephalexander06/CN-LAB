import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter server IP address: ");
        String ip = sc.nextLine();
        System.out.print("Enter server port number: ");
        int port = Integer.parseInt(sc.nextLine());
        Socket socket = new Socket(ip, port);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        System.out.print("Enter the name of the file to request: ");
        out.println(sc.nextLine());

        String pid = in.readLine();
        String status = in.readLine();

        if (status == null) {
            System.out.println("Server disconnected.");
        } else {
            System.out.println("Response from server (" + pid + ")");
            if (status.equals("FOUND")) {
                System.out.println("----- File Contents -----");
            }

            String line;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
            }
        }

        socket.close();
        sc.close();
    }
}
