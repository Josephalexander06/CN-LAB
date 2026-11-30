import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter order of matrix : ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Order must be positive.");
            return;
        }

        int[][] matrix = new int[n][n];
        int type = random.nextInt(4);

        // 0 = Upper, 1 = Lower, 2 = Diagonal, 3 = Normal
        System.out.println("\nGenerated Matrix");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = random.nextInt(50) + 1;

                if ((type == 0 && i > j) || (type == 1 && i < j)
                    || (type == 2 && i != j)) {
                    matrix[i][j] = 0;
                }
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        Socket socket = new Socket("localhost", 9002);
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        out.writeInt(n);
        out.writeObject(matrix);
        out.flush();

        DataInputStream in = new DataInputStream(socket.getInputStream());
        System.out.println("\nMatrix Type : " + in.readUTF());
        socket.close();
        sc.close();
    }
}
