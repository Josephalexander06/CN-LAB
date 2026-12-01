import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter server IP: ");
        String ip = sc.nextLine();
        System.out.print("Enter port: ");
        int port = Integer.parseInt(sc.nextLine());

        Socket socket = new Socket(ip, port);
        Scanner in = new Scanner(socket.getInputStream());
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        System.out.print("Enter file name: ");
        out.println(sc.nextLine());

        String pid = in.nextLine();
        String status = in.nextLine();
        System.out.println(pid);

        if (status.equals("FOUND")) {
            System.out.println("File Contents:");
        }

        while (in.hasNextLine()) {
            String line = in.nextLine();
            if (line.equals("<<END>>")) break;
            System.out.println(line);
        }

        socket.close();
        sc.close();
    }
}
