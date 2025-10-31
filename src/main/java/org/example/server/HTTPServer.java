package org.example.server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HTTPServer {
    private final int port;
    private static final int THREAD_POOL_SIZE = 10;

    public HTTPServer(int port){
        this.port = port;
    }

    public void start() throws IOException{
        try(ExecutorService threadPool = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
            ServerSocket serverSocket = new ServerSocket(port)
        ){
            while(true){
                Socket clientSocket = serverSocket.accept();
                threadPool.execute(() -> handleClient(clientSocket));
            }
        }
    }

    private void handleClient(Socket clientSocket){
        try(BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()))
        ){
            String clientInputLine;
            while((clientInputLine = in.readLine()) != null){
                if(clientInputLine.isEmpty()){
                    break;
                }
            }

            String body = """
                <html>
                    <head>
                        <title>Sample</title>
                    </head>
                    <body>
                        <h1>Testing my HTTP server..</h1>
                        <p>Abc</p>
                     </body>
                 </html>
            """;

            int length = body.length();

            LocalDateTime now = LocalDateTime.now();
            out.write("HTTP/1.0 200 OK\r\n");
            out.write("Date: " + now + "\r\n");
            out.write("Server: Custom Server\r\n");
            out.write("Content-Type: text/html\r\n");
            out.write("Content-Length: " + length + "\r\n");
            out.write("\r\n");
            out.write(body);


        }catch (IOException e){
            System.out.println("Something went wrong...");
        }finally {
            try{
                clientSocket.close();
            }catch (IOException e){
                System.out.println("Couldn't close client connection...");
            }
        }
    }

}
