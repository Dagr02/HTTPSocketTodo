import org.example.client.Client;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;

public class SimpleServerTest {
    @Test
    public void givenClient_TestServerResponseOnHelloShouldBeHelloClient() throws IOException {
        Client client = new Client();
        client.startConnection("127.0.0.1",6666);
        String response = client.sendMessage("Hello");
        Assertions.assertEquals("Hello client", response);
    }
}
