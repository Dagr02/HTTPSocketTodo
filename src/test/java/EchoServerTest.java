import org.example.client.Client;
import org.junit.jupiter.api.*;

import java.io.IOException;

public class EchoServerTest {
    public Client client;

    @BeforeEach
    public void setup() throws IOException {
        client = new Client();
        client.startConnection("127.0.0.1", 4444);
    }

    @AfterEach
    public void tearDown() throws IOException {
        client.stopConnection();
    }

    @Test
    public void givenClient_TestServerEchosClientMessagesCorrectly() throws IOException {
        String resp1 = client.sendMessage("hello");
        String resp2 = client.sendMessage("world");
        String resp3 = client.sendMessage("!");
        String resp4 = client.sendMessage(".");

        Assertions.assertEquals("hello", resp1);
        Assertions.assertEquals("world", resp2);
        Assertions.assertEquals("!", resp3);
        Assertions.assertEquals("good bye", resp4);
    }
}
