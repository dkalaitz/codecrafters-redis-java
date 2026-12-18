import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {

    static void main() {
        System.out.println("Logs from your program will appear here!");

        int port = 6379;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            serverSocket.setReuseAddress(true);

            StoreHandler storeHandler = new StoreHandler();
            while (true) {
                Socket clientSocket = serverSocket.accept();

                ClientHandler clientHandler = new ClientHandler(clientSocket, storeHandler);
                clientHandler.handleClientRequest();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
