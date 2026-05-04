import static org.junit.jupiter.api.Assertions.assertEquals;

import org.example.PathService;
import org.junit.jupiter.api.Test;

public class PathServiceTest {
    @Test
    void testPathCompatibility() {
        PathService service = new PathService();
        String result = service.getFullFilePath("data", "config.txt");

        // Lấy dấu gạch chéo THỰC TẾ của hệ điều hành đang chạy job
        String realSeparator = System.getProperty("file.separator");
        String expected = "data" + realSeparator + "config.txt";

        assertEquals(expected, result, "Đường dẫn không tương thích với OS hiện tại!");
    }
}
