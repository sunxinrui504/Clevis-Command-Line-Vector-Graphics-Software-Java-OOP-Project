import hk.edu.polyu.comp.comp2021.clevis.util.Logger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class LoggerTest {
    @TempDir
    Path tempDir;

    @Test
    void logWritesBothFiles() throws Exception {
        Path html=tempDir.resolve("log.html");
        Path txt=tempDir.resolve("log.txt");
        Logger logger=new Logger(html.toString(), txt.toString());
        logger.logCommand("circle c 0 0 5");

        assertTrue(Files.readString(txt).contains("circle c 0 0 5"));
        String h=Files.readString(html);
        assertTrue(h.contains("<td>1</td>"));
        assertTrue(h.contains("circle c 0 0 5"));
    }
}
