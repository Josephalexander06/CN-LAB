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

        if (in.hasNextLine()) {
            System.out.println(in.nextLine());
        }
        if (in.hasNextLine() && in.nextLine().equals("FOUND")) {
            System.out.println("File Contents:");
        }

        while (in.hasNextLine()) {
            System.out.println(in.nextLine());
        }

        socket.close();
        sc.close();
    }
}
