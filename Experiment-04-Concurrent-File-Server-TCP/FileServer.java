import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileServer {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(6000);
        long pid = ProcessHandle.current().pid();
        System.out.println("Server Started. PID: " + pid);

        while (true) {
            Socket socket = server.accept();
            FileHandler handler = new FileHandler(socket, pid);
            handler.start();
        }
    }
}

class FileHandler extends Thread {
    final Socket socket;
    long pid;

    FileHandler(Socket socket, long pid) {
        this.socket = socket;
        this.pid = pid;
    }

    public void run() {
        try (socket) {
            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String fileName = in.nextLine();
            System.out.println("Requested file: " + fileName);
            out.println("PID:" + pid);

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
            out.println("<<END>>");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
