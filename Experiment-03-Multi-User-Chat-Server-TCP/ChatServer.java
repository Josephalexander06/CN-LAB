import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    static Vector<ClientHandler> clients = new Vector<>();

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Chat Server Started...");

        while (true) {
            Socket socket = server.accept();
            System.out.println("New client connected");

            ClientHandler handler = new ClientHandler(socket);
            clients.add(handler);
            handler.start();
        }
    }
}

class ClientHandler extends Thread {
    Socket socket;
    BufferedReader in;
    PrintWriter out;
    String name;

    ClientHandler(Socket socket) throws IOException {
        this.socket = socket;
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    public void run() {
        try {
            name = in.readLine();
            if (name == null) return;

            broadcast(name + " joined the chat");

            String message;
            while ((message = in.readLine()) != null) {
                broadcast(name + ": " + message);
            }
        } catch (IOException e) {
            System.out.println(e);
        } finally {
            ChatServer.clients.remove(this);

            if (name != null) {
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
        synchronized (ChatServer.clients) {
            for (ClientHandler client : ChatServer.clients) {
                if (client != this) {
                    client.out.println(message);
                }
            }
        }
    }
}
