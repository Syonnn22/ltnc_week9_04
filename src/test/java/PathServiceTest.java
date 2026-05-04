import static org.junit.jupiter.api.Assertions.assertEquals;

import org.example.PathService;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

public class PathServiceTest {
    @Test
    void testGetFullFilePath() {
        PathService service = new PathService();
        String result = service.getFullFilePath("downloads", "report.pdf");

        // Tạo chuỗi mong đợi dựa trên hệ điều hành hiện tại
        String expected = Paths.get("downloads", "report.pdf").toString();
        assertEquals(expected, result);
    }
}
