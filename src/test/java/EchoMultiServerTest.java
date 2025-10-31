import org.example.client.Client;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EchoMultiServerTest {
    @Test
    public void givenClient1_whenServerResponds_thenCorrect() throws IOException {
        Client client1 = new Client();
        client1.startConnection("127.0.0.1", 5555);
        String msg1 = client1.sendMessage("hello");
        String msg2 = client1.sendMessage("world");
        String terminate = client1.sendMessage(".");

        assertEquals("hello", msg1);
        assertEquals("world", msg2);
        assertEquals("bye", terminate);
    }

    @Test
    public void givenClient2_whenServerResponds_thenCorrect() throws IOException {
        Client client2 = new Client();
        client2.startConnection("127.0.0.1", 5555);
        String msg1 = client2.sendMessage("hello");
        String msg2 = client2.sendMessage("world");
        String terminate = client2.sendMessage(".");

        assertEquals("hello", msg1);
        assertEquals("world", msg2);
        assertEquals("bye", terminate);
    }

}
