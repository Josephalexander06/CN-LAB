import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileServer {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(6000);
        System.out.println("File Server Started...");

        while (true) {
            Socket socket = server.accept();
            new Thread(() -> sendFile(socket)).start();
        }
    }

    static void sendFile(Socket socket) {
        try (socket) {
            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String fileName = in.nextLine();
            System.out.println("Requested file: " + fileName);
            out.println("PID:" + ProcessHandle.current().pid());

            File file = new File(fileName).getCanonicalFile();
            File folder = new File(".").getCanonicalFile();

            if (file.isFile() && folder.equals(file.getParentFile())) {
                Scanner reader = new Scanner(file);
                out.println("FOUND");

                while (reader.hasNextLine()) {
                    out.println(reader.nextLine());
                }
                reader.close();
            } else {
                out.println("NOTFOUND");
                out.println("File not found: " + fileName);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
