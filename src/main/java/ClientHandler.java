import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.Arrays;

public class ClientHandler implements Runnable {

    private final Socket clientSocket;
    private final StoreHandler storeHandler;

    public ClientHandler(Socket clientSocket, StoreHandler storeHandler) {
        this.clientSocket = clientSocket;
        this.storeHandler = storeHandler;
    }

    public void handleClientRequest() throws IOException {
        Thread thread = new Thread(this);
        thread.start();
    }

    @Override
    public void run() {
        try {
            InputStream inputStream = clientSocket.getInputStream();
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                byte[] request = Arrays.copyOf(buffer, bytesRead);
                byte[] response = ResponseHandler.getResponse(request, storeHandler);
                clientSocket.getOutputStream().write(response);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (clientSocket != null) {
                    clientSocket.close();
                }
            } catch (IOException e) {
                System.out.println("IOException: " + e.getMessage());
            }
        }
    }
}
