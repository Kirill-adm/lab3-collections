import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class ConsoleOutput {
    private final PrintStream original = System.out;
    private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();

    public void start() {
        buffer.reset();
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
    }

    public String stop() {
        System.setOut(original);

        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").trim();
    }
}
