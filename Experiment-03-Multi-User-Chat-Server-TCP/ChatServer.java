import java.io.*;
import java.net.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class ChatServer {
    static CopyOnWriteArrayList<ClientHandler> clients = new CopyOnWriteArrayList<>();

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Chat Server Started...");

        while (true) {
            Socket socket = server.accept();
            System.out.println("New client connected");
            new ClientHandler(socket).start();
        }
    }
}

class ClientHandler extends Thread {
    Socket socket;
    PrintWriter out;
    String name;

    ClientHandler(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            out = new PrintWriter(socket.getOutputStream(), true);

            name = in.readLine();
            if (name == null) return;

            ChatServer.clients.add(this);
            broadcast(name + " joined the chat");

            String message;
            while ((message = in.readLine()) != null) {
                broadcast(name + ": " + message);
            }
        } catch (IOException e) {
            System.out.println(e);
        } finally {
            if (ChatServer.clients.remove(this)) {
                broadcast(name + " left the chat");
            }
            try {
                socket.close();
            } catch (IOException e) {
                System.out.println(e);
            }
        }
    }

    void broadcast(String message) {
        for (ClientHandler client : ChatServer.clients) {
            if (client != this) {
                client.out.println(message);
            }
        }
    }
}
