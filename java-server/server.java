import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import com.sun.net.httpserver.HttpServer;

class Server {

    public static void main(String[] args) throws Exception {

        String hostname = InetAddress.getLocalHost().getHostName();

        HttpServer server = HttpServer.create(
                new InetSocketAddress(7070), 0);

        server.createContext("/", exchange -> {
            String response =
                "<h1>Responding Server: " + hostname + "java server"+"</h1>";

            exchange.sendResponseHeaders(200, response.length());

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        });

        server.start();
        System.out.println("Server running on port 7070");
    }
}