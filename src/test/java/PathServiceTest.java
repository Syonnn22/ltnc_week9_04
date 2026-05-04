import static org.junit.jupiter.api.Assertions.assertEquals;

import org.example.PathService;
import org.junit.jupiter.api.Test;

public class PathServiceTest {
    @Test
    void testGetFullFilePath() {
        PathService service = new PathService();
        String result = service.getFullFilePath("downloads", "report.pdf");

        // Mong đợi kết quả theo định dạng Windows
        assertEquals("downloads\\report.pdf", result);
    }
}
