import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(6000);
        long pid = ProcessHandle.current().pid();
        System.out.println("Concurrent File Server Started on port 6000 (PID: " + pid + ")");

        while (true) {
            Socket socket = server.accept();
            new FileHandler(socket, pid).start();
        }
    }
}

class FileHandler extends Thread {
    Socket socket;
    long pid;

    FileHandler(Socket socket, long pid) {
        this.socket = socket;
        this.pid = pid;
    }

    public void run() {
        try (Socket client = socket) {
            BufferedReader in = new BufferedReader(
                new InputStreamReader(client.getInputStream())
            );
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);

            String fileName = in.readLine();
            if (fileName == null) return;

            System.out.println("Requested file: " + fileName);
            out.println("PID:" + pid);

            File file = new File(fileName).getCanonicalFile();
            File folder = new File(".").getCanonicalFile();

            if (file.isFile() && folder.equals(file.getParentFile())) {
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    out.println("FOUND");
                    String line;
                    while ((line = reader.readLine()) != null) {
                        out.println(line);
                    }
                }
            } else {
                out.println("NOTFOUND");
                out.println("Requested file \"" + fileName + "\" does not exist on the server.");
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
