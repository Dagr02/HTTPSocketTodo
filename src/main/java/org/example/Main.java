package org.example;

import org.example.server.HTTPServer;

import java.io.IOException;

public class Main {
    static void main() throws IOException {
        int port = 8080;

        HTTPServer server = new HTTPServer(port);
        server.start();
    }
}
